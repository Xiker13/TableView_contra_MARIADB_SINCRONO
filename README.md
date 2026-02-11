# Ejercicio de TableView

Este es un proyecto de aplicación de escritorio creado con JavaFX que demuestra el uso de `TableView` para gestionar una lista de personas. La aplicación sigue el patrón de arquitectura **Modelo-Vista-Controlador (MVC)**.

## Características

*   **Visualización de Datos**: Muestra una lista de personas con sus detalles (ID, Nombre, Apellido, Fecha de Nacimiento) en una tabla.
*   **Agregar Persona**: Permite ingresar nuevos registros a través de un formulario con validación básica.
*   **Eliminar Selección**: Permite seleccionar una o varias filas de la tabla y eliminarlas.
*   **Restaurar Filas**: Restaura la tabla a su conjunto de datos inicial.
*   **Ordenamiento**: Las columnas de la tabla permiten ordenar los datos.

## Tecnologías Utilizadas

*   **Java 21**: Lenguaje de programación.
*   **JavaFX 21**: Framework para la interfaz gráfica de usuario.
*   **Maven**: Gestión de dependencias y construcción del proyecto.
*   **MariaDB**: Base de datos relacional.
*   **Docker**: Contenerización de la base de datos.

## Estructura del Proyecto (MVC)

El código fuente se encuentra en `src/main/java/org/xiker/` y está organizado de la siguiente manera:

*   **Model (`Person.java`)**: Define la estructura de datos de una persona utilizando propiedades de JavaFX (`SimpleStringProperty`, etc.) para el enlace de datos (data bonding).
*   **View (`view.fxml`)**: Archivo FXML que define la interfaz de usuario (Layouts, Botones, Tabla).
*   **Controller (`PersonController.java`)**: Gestiona la lógica de la aplicación, manejando los eventos de la vista y actualizando el modelo.
*   **Main (`Main.java`)**: Clase principal que extiende de `Application` e inicia la interfaz JavaFX.
*   **Lanzador (`Lanzador.java`)**: Clase auxiliar para iniciar la aplicación, útil para evitar conflictos con módulos de JavaFX en algunos entornos de ejecución.

## Configuración de Base de Datos (Docker)

Esta aplicación requiere una instancia de MariaDB para funcionar. Se incluye un archivo `docker-compose.yml` para facilitar la configuración.

1.  Asegúrate de tener **Docker** instalado y ejecutándose.
2.  Abre una terminal en la raíz del proyecto.
3.  Ejecuta el siguiente comando para iniciar la base de datos:

```bash
docker-compose up -d
```

Esto levantará un contenedor MariaDB en el puerto **3307** con el usuario `user` y contraseña `password`. El script `init.sql` inicializará la tabla y cargará datos de ejemplo automáticamente.

## Cómo Ejecutar

### Desde IntelliJ IDEA

1.  Abre el proyecto en IntelliJ IDEA.
2.  Navega a `src/main/java/org/xiker/Lanzador.java`.
3.  Haz clic derecho y selecciona "Run 'Lanzador.main()'".

### Desde Línea de Comandos (Maven)

Si tienes Maven instalado y configurado en tu PATH:

```bash
mvn clean javafx:run
```

## Autor

*   **xiker**
