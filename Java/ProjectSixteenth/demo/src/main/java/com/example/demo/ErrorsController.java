package com.example.demo;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class ErrorsController implements Initializable {
    @FXML
    private Label lbError;
    @FXML
    private Button btnError;
    @FXML
    private Label lbTitle;

    public Label getLbError(){
        return lbError;
    }

    public Label getLbTitle() {
        return lbTitle;
    }

    public void setLbError(Label lbError){
        this.lbError = lbError;
    }

    public void setLbTitle(Label lbTitle) {
        this.lbTitle = lbTitle;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Context.getInstance().setErrorsController(this);
    }
}

