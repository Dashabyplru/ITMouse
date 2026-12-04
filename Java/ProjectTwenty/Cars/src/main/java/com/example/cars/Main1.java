package com.example.cars;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main1 extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("Homepage.fxml"));
            primaryStage.setTitle("Homepage");
            primaryStage.setResizable(false);
            primaryStage.setMaxHeight(480);
            primaryStage.setMaxWidth(450);
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
        }
        catch(IOException E){
            E.printStackTrace();
        }
    }
}
