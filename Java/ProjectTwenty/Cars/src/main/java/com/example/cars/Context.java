package com.example.cars;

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
    RegisterController registerController;

    HelloController helloController;

    Homepage_Controller homepage_controller;

    moreCarController moreCarController;
    Error error;
    public void setRegisterController(RegisterController registerController) {
        this.registerController = registerController;
    }

    public RegisterController getRegisterController() {
        return registerController;
    }

    public HelloController getHelloController() {
        return helloController;
    }

    public void setHelloController(HelloController helloController) {
        this.helloController = helloController;
    }

    public Error getError() {
        if(error == null){
            error = new Error();
        }
        return error;
    }

    public void setError(Error error) {
        this.error = error;
    }

    public Homepage_Controller getHomepage_controller() {
        return homepage_controller;
    }

    public void setHomepage_controller(Homepage_Controller homepage_controller) {
        this.homepage_controller = homepage_controller;
    }

    public com.example.cars.moreCarController getMoreCarController() {
        return moreCarController;
    }

    public void setMoreCarController(com.example.cars.moreCarController moreCarController) {
        this.moreCarController = moreCarController;
    }
}
