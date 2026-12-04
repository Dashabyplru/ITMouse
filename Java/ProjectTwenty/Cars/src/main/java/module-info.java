module com.example.cars {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.mail;


    opens com.example.cars to javafx.fxml;
    exports com.example.cars;
}