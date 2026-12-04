package com.example.cars;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.util.Callback;

import java.net.URL;
import java.util.ResourceBundle;

public class CarsInfoController implements Initializable {

    @FXML
    private ListView<Car> lvCarsInfo;
    private ObservableList<Car> lvCars = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        lvCarsInfo.setCellFactory(new Callback<ListView<Car>, ListCell<Car>>() {
            @Override
            public ListCell<Car> call(ListView<Car> carListView) {
                return CarsListCell.newInstance();
            }
        });
        Car car_1 = new Car();
        car_1.setButtonText("Подробнее");
        car_1.setLbDescription("11111");
       car_1.setImagePath("/com/example/cars/Pict/Картинки для проекта/cars/chevrolet.jpg");
        Car car_2 = new Car();
        car_2.setButtonText("Подробнее");
        car_2.setLbDescription("22222");
        car_2.setImagePath("/com/example/cars/Pict/Картинки для проекта/cars/suzuki.jpg");
        Car car_3 = new Car();
        car_3.setButtonText("Подробнее");
        car_3.setLbDescription("33333");
        car_3.setImagePath("/com/example/cars/Pict/Картинки для проекта/cars/motors.PNG");

        lvCars.addAll(car_1,car_2,car_3);
        lvCarsInfo.setItems(lvCars);

    }
}
