package com.example.quiz;

public class Context {
    private static Context instance = null;

    private Context() {

    }

    public static Context getInstance() {
        if (instance == null) {
            instance = new Context();
        }
        return instance;
    }
    HelloController helloController;
    questionController questionController;

    RegisterController registerController;

    public questionController getQuestionController(){
        return questionController;
    }
    public void setQuestionControllerController(questionController quizController){
        this.questionController = quizController;
    }

    public void setHelloController(HelloController helloController) {
        this.helloController = helloController;
    }

    public HelloController getHelloController() {
        return helloController;
    }

    public RegisterController getRegisterController(){
        return registerController;
    }

    public void setRegisterController(RegisterController registerController) {
        this.registerController = registerController;
    }

}

