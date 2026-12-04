package com.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 650, 480);
        stage.setTitle("Demo!");
        stage.setScene(scene);
        stage.show();
       /* Person person1 = new Person(12,"Alex",120);
         Person person2 = new Person(13,"Steve",130);
        Person person3 = new Person(14,"Dmitry",140);
        Person person4 = new Person(15,"Denis",150);
        Person person5 = new Person(16,"Zahar",160);
        Person[] persons = new Person[]{person1,person2,person3,person4,person5}; */
        //String path = "peopleReport.txt";
    }

    public static void main(String[] args) {
        launch();
    }
}