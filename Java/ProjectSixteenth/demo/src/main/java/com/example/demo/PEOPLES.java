package com.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Window;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;

public class PEOPLES {
    @FXML
    private TextField name;
    @FXML
    private Label lbAge;

    @FXML
    private TextField age;
    @FXML
    private TextField height;

    File file;

    PrintWriter pw;

    public void openPath() throws IOException {
       /* if(file == null){
            Errors errors = new Errors();
            System.out.println("@@@@@");
            errors.call("!!","222");
        } */
            Window window = lbAge.getScene().getWindow();
            FileChooser fileChooser = new FileChooser();
            file = fileChooser.showOpenDialog(window);

    }


    public void Save(ActionEvent actionEvent) throws NumberFormatException, IOException {
        try{
            Person person = new Person((Double.parseDouble(age.getText())), name.getText(), Double.parseDouble(height.getText()));
            person.getHeight();
            person.getAge();
            person.printInfo(file.getAbsolutePath(),person);
        }
        catch(NumberFormatException e){
            Errors errors = new Errors();
            System.out.println("Данные");
            errors.call("Ошибка данных","Проверьте правильность введенных данных");
        }
        catch (NullPointerException e) {
            Errors errors = new Errors();
            System.out.println("Файл");
            errors.call("Ошибка пути","Нет такого путиЙ!");
        }
        catch (FileNotFoundException e) {
            Errors errors = new Errors();
            System.out.println("Файл");
            errors.call("Ошибка пути","Проверьте путь данных");
        }
       /* if(person.getAge().contains(",")){
            System.out.println("Возраст попали");
            person.setAge(person.getAge().replace(",","."));
            person.setAge(person.getAge().replace(",","."));
        }
        if(person.getHeight().contains(",")){
            System.out.println("Вес попали");
            person.getHeight().replace(",",".");
        } */




    }
    }