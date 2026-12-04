package com.example.quiz;

import com.example.quiz.Context;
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
        lbResult.setText("Вы ответили правильно "+ Context.getInstance().getQuestionController().getResult()+" из 10 вопросов");
    }

    public void closeResultWindow(MouseEvent mouseEvent) {
        Stage stage = (Stage) btnResult.getScene().getWindow();
        Stage stage1 = (Stage) Context.getInstance().getQuestionController().lbQuestion.getScene().getWindow();
        Stage stage2 = (Stage) Context.getInstance().getRegisterController().lbqw.getScene().getWindow();
        stage.close();
        stage1.close();
        stage2.close();
    }
}

