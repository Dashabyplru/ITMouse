package com.example.quiz;

public class Context {
    private static Context instance = null;
    private Context(){

    }
    public static Context getInstance(){
        if(instance == null){
            instance = new Context();
        }
        return instance;
    }

    QuizController quizController;

    public QuizController getQuizController(){
        return quizController;
    }
    public void setQuizController(QuizController quizController){
        this.quizController = quizController;
    }

}
