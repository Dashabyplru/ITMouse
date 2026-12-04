package com.example.filmscontroller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class ErrorsController implements Initializable {
    @FXML
    private Label lbError;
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
        com.example.filmscontroller.Context.getInstance().setErrorsController(this);
    }
}

