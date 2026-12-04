package com.example.findaccord;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.util.Duration;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ResourceBundle;


public class HelloController implements Initializable {
    @FXML
    Button btn1;
    @FXML
    Button btn2;
    @FXML
    Button btn3;
    @FXML
    Button btn4;
    @FXML
    Button btn5;
    @FXML
    Button btn6;
    @FXML
    Button btn7;
    @FXML
    Button btn8;
    @FXML
    Button btn9;
    @FXML
    Button btn10;
    @FXML
    Button btn11;
    @FXML
    Button btn12;

    Button[] buttons;

    ArrayList<Integer> list;

    int num;

    Button target = null;

    Button previous = null;
    public void click(ActionEvent actionEvent) {
        Button source = (Button) (actionEvent.getSource());
       /* target.setStyle("-fx-text-fill :  black; -fx-background-color :  #b5ff95;");
           if (target.getText().equals(target.getText())) {
               System.out.println("Super!");
           }
           else {
               target.setStyle("-fx-text-fill :  #b5ff95;");
               System.out.println("Nooo!");
           } */
        if (num == 0) {
            previous = source;
            source.setStyle("-fx-text-fill :  black; -fx-background-color :  #b5ff95;");
            num++;
        }
        else {
            target = source;
            target.setStyle("-fx-text-fill :  black; -fx-background-color :  #b5ff95;");
            if (previous.getText().equals(target.getText())) {
                System.out.println("Super!");
            }
            else {
                PauseTransition pause = new PauseTransition(Duration.seconds(1));
                pause.setOnFinished(e -> {
                    target.setStyle("-fx-text-fill :  #b5ff95; -fx-background-color :  #b5ff95;");
                    previous.setStyle("-fx-text-fill :  #b5ff95; -fx-background-color :  #b5ff95;");
                    System.out.println("Nooo!");
                });
                pause.play();
            }
            num = 0;
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        buttons  = new Button[]{btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn10, btn11, btn12};
        list = new ArrayList<>(Arrays.asList(1,1,2,2,3,3,4,4,5,5,6,6));
        Collections.shuffle(list);
        for(int i = 0; i< list.size();i++) {
                buttons[i].setText(String.valueOf(list.get(i)));
                //buttons[i].setStyle("-fx-background-color :  #b5ff95");
                buttons[i].setStyle("-fx-text-fill :   #b5ff95;-fx-background-color :  #b5ff95;");
            }
    }
}