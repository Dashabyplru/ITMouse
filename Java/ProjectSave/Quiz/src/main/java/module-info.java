module com.example.quiz {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;


    opens com.example.quiz to javafx.fxml;
    exports com.example.quiz;
}