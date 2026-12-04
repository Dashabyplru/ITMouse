package com.example.quiz;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.shape.Circle;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URL;
import java.util.ResourceBundle;

public class QuizController implements Initializable {
    @FXML
    private Label lbQuestion;
    @FXML
    private RadioButton rb1;
    @FXML
    private RadioButton rb2;
    @FXML
    private RadioButton rb3;
    @FXML
    private ToggleGroup rbAnswer;
    @FXML
     private Circle c1;
    @FXML
    private Circle c2;
    @FXML
    private Circle c3;
    @FXML
    private Circle c4;
    @FXML
    private Circle c5;
    @FXML
    private Circle c6;
    @FXML
    private Circle c7;
    @FXML
    private Circle c8;
    @FXML
    private Circle c9;
    @FXML
    private Circle c10;
    @FXML
    private Circle c11;
    @FXML
    private Circle c12;


    int k = 0;

   int result;
    Question[] q;
    Circle[] a;
    @FXML
    protected void NextQuestion() throws IOException {
        RadioButton selection = (RadioButton) rbAnswer.getSelectedToggle();
        if(selection.getText().equals(q[k].getRightAnswer())){
            a[k].setStyle("-fx-fill: green");
            result+=1;
        }
        else{
            a[k].setStyle("-fx-fill: red");
        }

        TxtController();

        k+=1;
        if(k == a.length){
            FXMLLoader fxmlLoader = new FXMLLoader(Quiz.class.getResource("/com/example/quiz/result.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 600, 430);
            Stage stage = new Stage();
            stage.setTitle("Result");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
            return;
        }
        a[k].setStyle("-fx-stroke: purple");
        lbQuestion.setText(q[k].getQuestion());
        rb1.setText(q[k].getAnswer()[0]);
        rb2.setText(q[k].getAnswer()[1]);
        rb3.setText(q[k].getAnswer()[2]);
    }
    public int getResult(){
        return result;
    }


    private PrintWriter pw;
    public void TxtController(){
        RadioButton selection = (RadioButton) rbAnswer.getSelectedToggle();
        if(selection.getText().equals(q[k].getRightAnswer())){
            pw.write(k+" вопрос: ваш ответ - "+selection.getText()+" ,правильный ответ - "+q[k].getRightAnswer()+" правильно");
            pw.print("\n");
        }
        else{
            pw.write(k+" вопрос: ваш ответ - "+selection.getText()+" ,правильный ответ - "+q[k].getRightAnswer()+" неправильно");
            pw.print("\n");
        }
        pw.flush();

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Context.getInstance().setQuizController(this);
        try{
            pw = new PrintWriter("Quiz.txt");
            pw.write("\n");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        Question question1 = new Question("Сколько элементов в таблице Менделеева?","118",new String[]{"113", "118", "119"});
        a = new Circle[]{c1,c2,c3,c4,c5,c6,c7,c8,c9,c10,c11,c12};
        lbQuestion.setText(question1.getQuestion());
        rb1.setText(question1.getAnswer()[0]);
        rb2.setText(question1.getAnswer()[1]);
        rb3.setText(question1.getAnswer()[2]);
        c1.setStyle("-fx-stroke: white");
        Question question2 = new Question("Какой самый легкий элемент в химии?","Водород",new String[]{"Водород","Кислород","Теннесин"});
        Question question3 = new Question("Кто создал таблицу Менделеева?","Д. Менделеев", new String[]{"Д. Менделеев", "С. Пушкин", "А. Менделеев"});
        Question question4 = new Question("Какой именно химический элемент назван в честь России?"," Рутений", new String[]{" Рутений", " Дубний", "Оганесон"});
        Question question5 = new Question("В каком году Менделлев открыл Периодический закон?","1870", new String[]{"1869", "1872", "1870"});
        Question question6 = new Question("Каким символом обазначается кремний?","Si", new String[]{"S", "Si", "Ba"});
        Question question7 = new Question("Каким символом обозначается кислород?","O", new String[]{"Mg", "Cu", "O"});
        Question question8 = new Question("Каким символом обозначается хлор?","Cl", new String[]{"Cl", "Ag", "Fe"});
        Question question9 = new Question("Каким символом обозначается калий?", "K", new String[]{"B", "K", "ca"});
        Question question10 = new Question("Каким символом обозначается алюминий?","Al", new String[]{"Na", "N", "Al"});
        Question question11 = new Question("Каким символом обозначается кальций?","Ca", new String[]{"Ca", "Br", "H"});
        Question question12 = new Question("Каким символом обозначается железо?","Fe", new String[]{"Mg", "Fe", "Zn"});
        q = new Question[]{question1,question2,question3,question4,question5,question6,question7,question8,
                question9,question10,question11,question12};
        result = 0;
        File file = new File("Quiz.txt");
    }
}