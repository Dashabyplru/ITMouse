module com.example.filmscontroller {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.filmscontroller to javafx.fxml;
    exports com.example.filmscontroller;
}