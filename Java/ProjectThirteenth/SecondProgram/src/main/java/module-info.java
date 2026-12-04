module com.example.secondprogramm {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.secondprogramm to javafx.fxml;
    exports com.example.secondprogramm;
}