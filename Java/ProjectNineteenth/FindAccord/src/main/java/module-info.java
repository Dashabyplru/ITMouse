module com.example.findaccord {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.findaccord to javafx.fxml;
    exports com.example.findaccord;
}