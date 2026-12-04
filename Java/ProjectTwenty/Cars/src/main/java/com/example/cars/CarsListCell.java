package com.example.cars;

import javafx.animation.ScaleTransition;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class CarsListCell extends ListCell<Car> implements Initializable {

    @FXML
    public Button btnMore;

    @FXML
    private ImageView imvCar;
    @FXML
    public Label lbDescription;
    @FXML
    private GridPane root;
    private Car model;

    public GridPane getRoot() {
        return root;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        updateSelected(false);
        for(Node node : getRoot().getChildrenUnmodifiable()){
            node.focusedProperty().addListener(new ChangeListener<Boolean>() {
                @Override
                public void changed(ObservableValue<? extends Boolean> observableValue, Boolean oldValue, Boolean newValue) {
                    if(!newValue){
                        commitEdit(model);
                    }
                }
            });
        }
        setGraphic(root);
    }
    public static  CarsListCell newInstance(){
        FXMLLoader loader = new FXMLLoader(CarsListCell.class.getResource("/com/example/cars/CarsListCell.fxml"));
        try{
            loader.load();
            return loader.getController();
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void commitEdit(Car newValue){
        newValue = (newValue == null) ? this.model : newValue;
        super.commitEdit(newValue);
        newValue.setLbDescription(lbDescription.textProperty().get());
        newValue.setButtonText(btnMore.textProperty().get());
    }

    @Override
    protected void updateItem(Car item, boolean empty) {
        super.updateItem(item,empty);
        getRoot().getChildrenUnmodifiable().forEach(c -> c.setVisible(!empty));

        if(!empty && item != null && !item.equals(this.model)){
            imvCar.imageProperty().set(new Image(item.getImagePath()));
            btnMore.textProperty().set(item.getButtonText());
            lbDescription.textProperty().set(item.getLbDescription());
        }
        this.model = item;
    }
    public void updateSelected(boolean selected){
        super.updateSelected(selected);
        getRoot().getChildrenUnmodifiable().forEach(c -> {
            c.setMouseTransparent(!selected);
            c.setFocusTraversable(selected);
        });
        if(selected){
            startEdit();
        }
        else{
            if(model != null){
                commitEdit(model);
            }
        }
    }

    public void more(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(moreCarController.class.getResource("moreCar.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 330);
        Stage stage = new Stage();
        stage.setTitle("More");
        stage.setScene(scene);
        Context.getInstance().getMoreCarController().LB.setText(lbDescription.getText());
        stage.show();
    }

    public void btnCursor(MouseEvent mouseEvent) {
        Duration duration = Duration.millis(800);
        ScaleTransition scaleTransition = new ScaleTransition(duration,btnMore);
        scaleTransition.setByX(0.1);
        scaleTransition.setByY(0.1);
        scaleTransition.setAutoReverse(true);
        scaleTransition.setCycleCount(2);
        scaleTransition.play();
    }
}
