package com.example.cars;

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



    public void call(String message){
        try {
            setMessage(message);
            System.out.println(message);
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Error.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 600, 430);
            Stage stage = new Stage();
            stage.setTitle("Error!");
            stage.setScene(scene);
            stage.show();
        }
        catch (IOException E){
            E.printStackTrace();
        }
    }
}