package com.example.secondprogramm;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Button btn3;
    @FXML
    private Button btn2;
    @FXML
    private Button btn4;
    @FXML
    private Button btn5;

    @FXML
    protected void onTranslateClickControl2() {
        if (btn2.getText().equals("Top")) {
            btn2.setText("Вверх");
        }
        else if (btn2.getText().equals("Вверх")) {
            btn2.setText("Top");
        }
    }
    @FXML
    protected void onTranslateClickControl3() {
        if (btn3.getText().equals("Right")) {
            btn3.setText("Вправо");
        }
        else if(btn3.getText().equals("Вправо")) {
            btn3.setText("Right");
        }
    }
    @FXML
    protected void onTranslateClickControl4(){
        if (btn4.getText().equals("Bottom")) {
            btn4.setText("Вниз");
        }
        else if (btn4.getText().equals("Вниз")){
            btn4.setText("Bottom");
        }
        }
    @FXML
    protected void onTranslateClickControl5() {
        if (btn5.getText().equals("Left")) {
            btn5.setText("Влево");
        }
        else if (btn5.getText().equals("Влево")){
            btn5.setText("Left");
        }
    }
    }


