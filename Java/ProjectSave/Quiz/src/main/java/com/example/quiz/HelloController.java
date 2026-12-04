package com.example.quiz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ResourceBundle;

public class HelloController implements Initializable{
    @FXML
    public ToggleGroup rbAnswers;


    File data;

    File papka;
    String[] words;

    private ArrayList arrayList;

    private  File[] arrayList1;

    public ArrayList getArrayList() {
        return arrayList;
    }

    public File[] getArrayList1() {
        return arrayList1;
    }

    public void USA(ActionEvent actionEvent) throws IOException {
        data = new File("USA.text");
        papka = new File("src\\main\\resources\\USA");
        arrayList = new ArrayList<>();
        arrayList1 = papka.listFiles();
        System.out.println(Arrays.deepToString(arrayList1));
        try (BufferedReader reader = new BufferedReader(new FileReader(data))) {
            while (reader.ready()) {
                words = reader.readLine().split(" \\| ");
                arrayList.add(words);
            }
            //System.out.println(Arrays.deepToString(arrayList.toArray()));
        }
        catch (IOException e) {
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 720, 500);
        Stage stage = new Stage();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public void UK(ActionEvent actionEvent) throws IOException {
        data = new File("UK.text");
        papka = new File("src\\main\\resources\\UK");
        arrayList = new ArrayList<>();
        arrayList1 = papka.listFiles();
        System.out.println(Arrays.deepToString(arrayList1));
        try (BufferedReader reader = new BufferedReader(new FileReader(data))) {
            while (reader.ready()) {
                words = reader.readLine().split(" \\| ");
                arrayList.add(words);
            }
            //System.out.println(Arrays.deepToString(arrayList.toArray()));
        }
        catch (IOException e) {
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 720, 500);
        Stage stage = new Stage();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public void UAE(ActionEvent actionEvent) throws IOException {
        data = new File("UAE.text");
        papka = new File("src\\main\\resources\\UAE");
        arrayList = new ArrayList<>();
        arrayList1 = papka.listFiles();
        System.out.println(Arrays.deepToString(arrayList1));
        try (BufferedReader reader = new BufferedReader(new FileReader(data))) {
            while (reader.ready()) {
                words = reader.readLine().split(" \\| ");
                arrayList.add(words);
            }
            //System.out.println(Arrays.deepToString(arrayList.toArray()));
        }
        catch (IOException e) {
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 720, 500);
        Stage stage = new Stage();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public void Indonesia(ActionEvent actionEvent) throws IOException {
        data = new File("Indonesia.text");
        papka = new File("src\\main\\resources\\Indonesia");
        arrayList = new ArrayList<>();
        arrayList1 = papka.listFiles();
        System.out.println(Arrays.deepToString(arrayList1));
        try (BufferedReader reader = new BufferedReader(new FileReader(data))) {
            while (reader.ready()) {
                words = reader.readLine().split(" \\| ");
                arrayList.add(words);
            }
            //System.out.println(Arrays.deepToString(arrayList.toArray()));
        }
        catch (IOException e) {
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 720, 500);
        Stage stage = new Stage();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public void Georgia(ActionEvent actionEvent) throws IOException {
        data = new File("Georgia.text");
        papka = new File("src\\main\\resources\\Georgia");
        arrayList = new ArrayList<>();
        arrayList1 = papka.listFiles();
        System.out.println(Arrays.deepToString(arrayList1));
        try (BufferedReader reader = new BufferedReader(new FileReader(data))) {
            while (reader.ready()) {
                words = reader.readLine().split(" \\| ");
                arrayList.add(words);
            }
            //System.out.println(Arrays.deepToString(arrayList.toArray()));
        }
        catch (IOException e) {
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 720, 500);
        Stage stage = new Stage();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
    int result;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Context.getInstance().setHelloController(this);
        result = 0;
    }


}