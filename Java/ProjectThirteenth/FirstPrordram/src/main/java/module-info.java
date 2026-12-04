module com.example.firstprordramm {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.firstprordramm to javafx.fxml;
    exports com.example.firstprordramm;
}