package com.example.cars;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class ErrorsController implements Initializable {
    @FXML
    private Label lbError;


    public Label getLbError(){
        return lbError;
    }


    public void setLbError(Label lbError){
        this.lbError = lbError;
    }



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        String a = Context.getInstance().getError().getMessage();
        System.out.println(a);
        lbError.setText(a);
    }
}
