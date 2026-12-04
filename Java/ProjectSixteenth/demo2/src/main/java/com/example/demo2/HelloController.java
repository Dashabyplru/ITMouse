package com.example.demo2;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;

public class HelloController {
    @FXML
    private TextField tfLogin;

    @FXML
    private TextField tfPassword;

    @FXML
    private TextField tfConfirmPassword;
    @FXML
    protected void Login() throws IOException {
        try {

            person.checkPassword();
            person.checkConfirm();
            person.checkLogin();
        }
        catch (WrongPasswordException e){
            Error error = new Error();
            System.out.println(e.getMessage());
            error.call("Ошибка!!!",e.getMessage());
        }

        catch(NullPointerException e){
            Error error = new Error();
            error.call("Ошибка!!!",e.getMessage());
        }
        catch (WrongLoginException e){
            Error error = new Error();
            error.call("Ошибка!!!",e.getMessage());
        }
    }

    public void LLogin(ActionEvent actionEvent) throws IOException {
        try {
            person person = new person(tfLogin.getText(),tfPassword.getText(),tfConfirmPassword.getText());
            person.checkPassword();
            person.checkConfirm();
            person.checkLogin();
        }
        catch (WrongPasswordException e){
            Error error = new Error();
            System.out.println("m"+e.getMessage());
            error.call("Ошибка!!!",e.getMessage());
        }

        catch(NullPointerException e){
            Error error = new Error();
            error.call("Ошибка!!!",e.getMessage());
        }
        catch (WrongLoginException e){
            Error error = new Error();
            System.out.println("m1"+e.getMessage());
            error.call("Ошибка!!!",e.getMessage());
        }
    }
}