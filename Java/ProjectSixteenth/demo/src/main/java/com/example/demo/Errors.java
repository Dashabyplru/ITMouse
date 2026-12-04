package com.example.demo;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class Errors {
    private String message;
    private String title;


    public void setMessage(String message){
        this.message = message;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public String getMessage(){
        return message;
    }

    public String getTitle() {
        return title;
    }

    public void call(String message,String title) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Errors.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 430);
        Stage stage = new Stage();
        stage.setTitle("Error!");
        stage.setScene(scene);
        System.out.println(message);
        Context.getInstance().getErrorsController().getLbError().setText(message);
        Context.getInstance().getErrorsController().getLbTitle().setText(title);
        stage.show();
        //lbError.setText(message);
        //lbTitle.setText(title);
    }
}
