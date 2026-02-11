module org.xiker {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.sql;

    opens org.xiker to javafx.fxml;

    exports org.xiker;
}
