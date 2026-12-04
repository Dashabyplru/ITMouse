package com.example.demo2;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Error {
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
        System.out.println(message + " " + title);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Error.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 430);
        Stage stage = new Stage();
        stage.setTitle("Error!");
        stage.setScene(scene);
        com.example.demo2.Context.getInstance().getErrorsController().getLbError().setText(message);
        com.example.demo2.Context.getInstance().getErrorsController().getLbTitle().setText(title);
        stage.show();
        //lbError.setText(message);
        //lbTitle.setText(title);
    }
}
