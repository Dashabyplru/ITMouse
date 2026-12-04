package com.example.cars;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class moreCarController implements Initializable {
    @FXML
    public Label LB;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Context.getInstance().setMoreCarController(this);
    }
}
