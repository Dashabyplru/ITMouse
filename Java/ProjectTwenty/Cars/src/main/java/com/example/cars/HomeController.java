package com.example.cars;

import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

import java.io.IOException;

public class HomeController {
    @FXML
    public AnchorPane homes;

    public void createPage(MouseEvent mouseEvent) throws IOException {
        homes = FXMLLoader.load(getClass().getResource("/com/example/cars/CarsInfo.fxml"));
        setNode(homes);
    }
    private void setNode(Node node) {
        Context.getInstance().getHomepage_controller().holderPane.getChildren().clear();
        Context.getInstance().getHomepage_controller().holderPane.getChildren().add((Node) node);
        FadeTransition ft = new FadeTransition(Duration.millis(1500));
        ft.setNode(node);
        ft.setFromValue(0.1);
        ft.setToValue(1);
        ft.setCycleCount(1);
        ft.setAutoReverse(false);
        ft.play();
    }
}
