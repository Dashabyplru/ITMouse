package com.example.quiz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URL;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class questionController implements Initializable {

    ArrayList <String[]> b;
    int result;
    int k = 0 ;

    File[] a;

    @FXML
    public Label lbQuestion;
    @FXML
    public RadioButton rb1;
    public RadioButton rb2;

    public RadioButton rb3;

    public ImageView ivQuestion;

    @FXML
    public ToggleGroup rbAnswers;

    PrintWriter pw;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        b = Context.getInstance().getHelloController().getArrayList();
        a = Context.getInstance().getHelloController().getArrayList1();
        lbQuestion.setText( b.get(0)[0]);
        rb1.setText( b.get(0)[1]);
        rb2.setText( b.get(0)[2]);
        rb3.setText(b.get(0)[3]);
        ivQuestion.setImage(new Image(a[0].getAbsolutePath()));
        result = 0;
        Context.getInstance().setQuestionControllerController(this);
        try{
            pw = new PrintWriter("Quiz.txt");
            pw.write("\n");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void NextQuestion(ActionEvent actionEvent) throws IOException {
            RadioButton selection = (RadioButton) rbAnswers.getSelectedToggle();
            if (selection.getText().equals((b.get(k)[4]))) {
                result++;
            }
        TxtController();
        k++;
        if(k == 10){
            FXMLLoader fxmlLoader = new FXMLLoader(Question.class.getResource("/com/example/quiz/register.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 630, 400);
            Stage stage = new Stage();
            stage.setTitle("Register");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
            System.out.println(result);
            return;
        }



        lbQuestion.setText(b.get(k)[0]);
        rb1.setText(b.get(k)[1]);
        rb2.setText(b.get(k)[2]);
        rb3.setText(b.get(k)[3]);
        ivQuestion.setImage(new Image(a[k].getAbsolutePath()));
    }

    public int getResult() {
        return result;
    }

    public void TxtController(){
        RadioButton selection = (RadioButton) rbAnswers.getSelectedToggle();
        if (selection.getText().equals((b.get(k)[4]))){
            pw.write(k+" вопрос: ваш ответ - "+selection.getText()+" ,правильный ответ - "+b.get(k)[4]+" правильно");
            pw.print("\n");
        }
        else{
            pw.write(k+" вопрос: ваш ответ - "+selection.getText()+" ,правильный ответ - "+b.get(k)[4]+" неправильно");
            pw.print("\n");
        }
        pw.flush();

    }
}
