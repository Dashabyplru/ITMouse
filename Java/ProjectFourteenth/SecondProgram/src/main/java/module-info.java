module com.example.secondprogram {
    requires javafx.controls;
    requires javafx.fxml;
    requires jfxrt;


    opens com.example.secondprogram to javafx.fxml;
    exports com.example.secondprogram;
}