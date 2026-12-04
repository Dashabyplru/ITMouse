module com.example.maiiin {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.maiiin to javafx.fxml;
    exports com.example.maiiin;
}