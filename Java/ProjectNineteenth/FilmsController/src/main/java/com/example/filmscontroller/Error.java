package com.example.filmscontroller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Error {
    private String message;


    public void setMessage(String message) {
        this.message = message;
    }



    public String getMessage() {
        return message;
    }



    public void call(String message) throws IOException {
        System.out.println(message);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Error.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 430);
        Stage stage = new Stage();
        stage.setTitle("Error!");
        stage.setScene(scene);
        com.example.filmscontroller.Context.getInstance().getFilmsController().getTxName().setText(message);
        stage.show();
    }
}
