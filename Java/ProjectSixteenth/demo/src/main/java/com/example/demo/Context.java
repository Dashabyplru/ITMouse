package com.example.demo;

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

    ErrorsController errorsController;

    public ErrorsController getErrorsController(){
        return errorsController;
    }
    public void setErrorsController(ErrorsController errorController){
        this.errorsController = errorController;
    }

}

