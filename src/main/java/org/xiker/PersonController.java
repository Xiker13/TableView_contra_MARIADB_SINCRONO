package org.xiker;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador para la vista principal de la aplicación.
 * Maneja la lógica de interacción con la tabla y la base de datos MariaDB (modo
 * síncrono).
 *
 * @author xiker
 */
public class PersonController {

    @FXML
    private TextField firstNameField;
    @FXML
    private TextField lastNameField;
    @FXML
    private DatePicker birthDatePicker;
    @FXML
    private TableView<Person> personTable;
    @FXML
    private TableColumn<Person, Number> idColumn;
    @FXML
    private TableColumn<Person, String> firstNameColumn;
    @FXML
    private TableColumn<Person, String> lastNameColumn;
    @FXML
    private TableColumn<Person, LocalDate> birthDateColumn;

    private ObservableList<Person> personData = FXCollections.observableArrayList();

    /**
     * Inicializa el controlador. Se llama automáticamente después de cargar el
     * FXML.
     */
    @FXML
    public void initialize() {
        // Configurar selección múltiple
        personTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        // Inicializar las columnas de la tabla
        idColumn.setCellValueFactory(cellData -> cellData.getValue().idProperty());
        firstNameColumn.setCellValueFactory(cellData -> cellData.getValue().firstNameProperty());
        lastNameColumn.setCellValueFactory(cellData -> cellData.getValue().lastNameProperty());
        birthDateColumn.setCellValueFactory(cellData -> cellData.getValue().birthDateProperty());

        // Cargar datos desde la base de datos
        loadDataFromDatabase();

        personTable.setItems(personData);
    }

    private void loadDataFromDatabase() {
        personData.clear();
        String query = "SELECT * FROM person";

        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                Date birthDateSql = rs.getDate("birth_date");
                LocalDate birthDate = birthDateSql != null ? birthDateSql.toLocalDate() : null;

                personData.add(new Person(id, firstName, lastName, birthDate));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error de Base de Datos", "No se pudieron cargar los datos: " + e.getMessage());
        }
    }

    /**
     * Maneja el evento de agregar una nueva persona.
     */
    @FXML
    private void handleAddPerson() {
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        LocalDate birthDate = birthDatePicker.getValue();

        if (isValidInput(firstName, lastName, birthDate)) {
            String insertSQL = "INSERT INTO person (first_name, last_name, birth_date) VALUES (?, ?, ?)";

            try (Connection conn = DatabaseConnection.getConnection();
                    PreparedStatement pstmt = conn.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {

                pstmt.setString(1, firstName);
                pstmt.setString(2, lastName);
                pstmt.setDate(3, Date.valueOf(birthDate));

                int affectedRows = pstmt.executeUpdate();

                if (affectedRows > 0) {
                    try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            int newId = generatedKeys.getInt(1);
                            Person newPerson = new Person(newId, firstName, lastName, birthDate);
                            personData.add(newPerson);
                            clearFields();
                        }
                    }
                }

            } catch (SQLException e) {
                e.printStackTrace();
                showAlert("Error al Insertar", "No se pudo agregar la persona: " + e.getMessage());
            }
        }
    }

    /**
     * Maneja el evento de eliminar las personas seleccionadas.
     */
    @FXML
    private void handleDeletePerson() {
        List<Person> selectedPeople = new ArrayList<>(personTable.getSelectionModel().getSelectedItems());

        if (!selectedPeople.isEmpty()) {
            String deleteSQL = "DELETE FROM person WHERE id = ?";

            try (Connection conn = DatabaseConnection.getConnection();
                    PreparedStatement pstmt = conn.prepareStatement(deleteSQL)) {

                conn.setAutoCommit(false); // Transacción para atomicidad

                for (Person person : selectedPeople) {
                    pstmt.setInt(1, person.getId());
                    pstmt.addBatch();
                }

                pstmt.executeBatch();
                conn.commit();

                // Actualizar la vista solo si la DB fue exitosa
                personData.removeAll(selectedPeople);
                personTable.getSelectionModel().clearSelection();

            } catch (SQLException e) {
                e.printStackTrace();
                showAlert("Error al Eliminar", "No se pudieron eliminar los registros: " + e.getMessage());
            }
        } else {
            showAlert("Ninguna Selección", "Por favor selecciona una persona en la tabla.");
        }
    }

    /**
     * Restaura las filas iniciales en la tabla (Resetea la tabla de la DB a valores
     * predeterminados).
     */
    @FXML
    private void handleRestoreRows() {
        // En este contexto, "Restaurar" significará borrar todo y recargar los datos
        // iniciales de ejemplo
        // O simplemente recargar desde la DB si se prefiere no ser destructivo.
        // Asumiremos que el usuario quiere resetear la DB al estado inicial del
        // ejercicio.

        String truncateSQL = "TRUNCATE TABLE person";
        String insertSQL = "INSERT INTO person (first_name, last_name, birth_date) VALUES " +
                "('Ashwin', 'Sharan', '2012-10-11')," +
                "('Advik', 'Sharan', '2012-10-11')," +
                "('Layne', 'Estes', '2011-12-16')," +
                "('Mason', 'Boyd', '2003-04-20')," +
                "('Babalu', 'Sharan', '1980-01-10')";

        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement()) {

            conn.setAutoCommit(false);
            stmt.executeUpdate(truncateSQL);
            stmt.executeUpdate(insertSQL);
            conn.commit();

            loadDataFromDatabase();

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error al Restaurar", "No se pudo restaurar la base de datos: " + e.getMessage());
        }
    }

    /**
     * Valida la entrada del usuario.
     */
    private boolean isValidInput(String firstName, String lastName, LocalDate birthDate) {
        if (firstName == null || firstName.isEmpty()) {
            showAlert("Input Inválido", "El nombre no puede estar vacío.");
            return false;
        }
        if (lastName == null || lastName.isEmpty()) {
            showAlert("Input Inválido", "El apellido no puede estar vacío.");
            return false;
        }
        if (birthDate == null) {
            showAlert("Input Inválido", "Debe seleccionar una fecha de nacimiento.");
            return false;
        }
        return true;
    }

    /**
     * Limpia los campos de entrada.
     */
    private void clearFields() {
        firstNameField.clear();
        lastNameField.clear();
        birthDatePicker.setValue(null);
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
