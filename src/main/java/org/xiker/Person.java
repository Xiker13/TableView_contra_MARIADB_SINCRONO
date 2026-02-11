package org.xiker;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import java.time.LocalDate;

/**
 * Clase que representa una persona con propiedades observables para JavaFX.
 *
 * @author xiker
 */
public class Person {
    private final SimpleIntegerProperty id;
    private final SimpleStringProperty firstName;
    private final SimpleStringProperty lastName;
    private final SimpleObjectProperty<LocalDate> birthDate;

    /**
     * Constructor de la clase Person.
     *
     * @param id        Identificador de la persona.
     * @param firstName Nombre de la persona.
     * @param lastName  Apellido de la persona.
     * @param birthDate Fecha de nacimiento de la persona.
     */
    public Person(int id, String firstName, String lastName, LocalDate birthDate) {
        this.id = new SimpleIntegerProperty(id);
        this.firstName = new SimpleStringProperty(firstName);
        this.lastName = new SimpleStringProperty(lastName);
        this.birthDate = new SimpleObjectProperty<>(birthDate);
    }

    /**
     * Obtiene el ID de la persona.
     *
     * @return El ID de la persona.
     */
    public int getId() {
        return id.get();
    }

    /**
     * Propiedad observable del ID.
     *
     * @return La propiedad del ID.
     */
    public SimpleIntegerProperty idProperty() {
        return id;
    }

    /**
     * Establece el ID de la persona.
     *
     * @param id El nuevo ID.
     */
    public void setId(int id) {
        this.id.set(id);
    }

    /**
     * Obtiene el nombre de la persona.
     *
     * @return El nombre de la persona.
     */
    public String getFirstName() {
        return firstName.get();
    }

    /**
     * Propiedad observable del nombre.
     *
     * @return La propiedad del nombre.
     */
    public SimpleStringProperty firstNameProperty() {
        return firstName;
    }

    /**
     * Establece el nombre de la persona.
     *
     * @param firstName El nuevo nombre.
     */
    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    /**
     * Obtiene el apellido de la persona.
     *
     * @return El apellido de la persona.
     */
    public String getLastName() {
        return lastName.get();
    }

    /**
     * Propiedad observable del apellido.
     *
     * @return La propiedad del apellido.
     */
    public SimpleStringProperty lastNameProperty() {
        return lastName;
    }

    /**
     * Establece el apellido de la persona.
     *
     * @param lastName El nuevo apellido.
     */
    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    /**
     * Obtiene la fecha de nacimiento de la persona.
     *
     * @return La fecha de nacimiento.
     */
    public LocalDate getBirthDate() {
        return birthDate.get();
    }

    /**
     * Propiedad observable de la fecha de nacimiento.
     *
     * @return La propiedad de la fecha de nacimiento.
     */
    public SimpleObjectProperty<LocalDate> birthDateProperty() {
        return birthDate;
    }

    /**
     * Establece la fecha de nacimiento de la persona.
     *
     * @param birthDate La nueva fecha de nacimiento.
     */
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate.set(birthDate);
    }
}
