package com.example.firstprogram;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private Button btn1;
    @FXML
    private Button btn;
    @FXML
    private TextField TextField;
    @FXML
    private TextField TextField1;

    @FXML
    protected void onSignInButtonClick() {
        System.out.println(TextField.getText()+" "+TextField1.getText());
    }
}