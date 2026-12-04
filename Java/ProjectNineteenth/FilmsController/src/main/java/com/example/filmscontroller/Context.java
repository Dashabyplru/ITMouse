package com.example.filmscontroller;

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
    FilmsController filmsController;
    ErrorsController errorsController;

    public FilmsController getFilmsController() {
        return filmsController;
    }

    public void setFilmsController(FilmsController filmsController) {
        this.filmsController = filmsController;
    }


    public void setErrorsController(ErrorsController errorsController) {
        this.errorsController = errorsController;
    }
}

