module com.example.seventhprogram {
    requires javafx.controls;
    requires javafx.fxml;
    requires jfxrt;


    opens com.example.seventhprogram to javafx.fxml;
    exports com.example.seventhprogram;
}