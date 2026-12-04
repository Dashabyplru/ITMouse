package com.example.quiz;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class ResultController implements Initializable {
    @FXML
    private Button btnResult;
    @FXML
    private Label lbResult;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        lbResult.setText("Вы ответили правильно "+Context.getInstance().getQuizController().getResult()+" из 12 вопросов");
    }

    public void closeResultWindow(MouseEvent mouseEvent) {
        Stage stage = (Stage) btnResult.getScene().getWindow();
        stage.close();
    }
    }

