package com.example.cars;

import com.example.cars.DBconnection.DBHandle;
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class Homepage_Controller implements Initializable {

    @FXML
    AnchorPane home;

    @FXML
    AnchorPane holderPane;

    @FXML
    Circle Avatar;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Context.getInstance().setHomepage_controller(this);
        String path = null;
        // URL u = HomepageController.class.getResource("/com/example/cars/Pictures/icons8-carpool-48.png");
        URL u = HomepageController.class.getResource(Context.getInstance().getHelloController().path);
        try{
            path = "file:///" + Paths.get(u.toURI()).toFile().getAbsolutePath();
        }
        catch(NullPointerException | URISyntaxException ex){
            File f = new File(Context.getInstance().getHelloController().path);
            path = "file:///" + Paths.get(f.getAbsolutePath());
        }
        //Avatar.setFill(new ImagePattern(new Image(Context.getInstance().getHelloController().path)));
        Avatar.setFill(new ImagePattern(new Image(path)));
        //Avatar.setFill(new ImagePattern(new Image("Pict/icons8-carpool-48.png")));
        try {
            createPage();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void createPage() throws IOException {
        home = FXMLLoader.load(getClass().getResource("/com/example/cars/Home.fxml"));
        setNode(home);
    }

    private void setNode(Node node) {
        holderPane.getChildren().clear();
        holderPane.getChildren().add((Node) node);
        FadeTransition ft = new FadeTransition(Duration.millis(1500));
        ft.setNode(node);
        ft.setFromValue(0.1);
        ft.setToValue(1);
        ft.setCycleCount(1);
        ft.setAutoReverse(false);
        ft.play();
    }

    public void closeWindow(ActionEvent actionEvent) {
        Stage stage = (Stage) home.getScene().getWindow();
        stage.close();
    }

    DBHandle dbHandle = new DBHandle();
    Connection connection;

    PreparedStatement preparedStatement;
    public void openWindows(MouseEvent mouseEvent) {
        FileChooser fileChooser = new FileChooser();
        Window window = holderPane.getScene().getWindow();
        File file = fileChooser.showOpenDialog(window);
        System.out.println(Context.getInstance().getHelloController().tfName.getText());
        String a = "UPDATE personInfo SET imagePath = \"" + file.getAbsolutePath() + "\"" + "WHERE names = \""
                + Context.getInstance().getHelloController().tfName.getText() + "\"";
        connection = HelloController.getConnection();
        try {
            preparedStatement = connection.prepareStatement(a);
            preparedStatement.executeUpdate();
        }
        catch (SQLException E){
            E.printStackTrace();
        }
        Avatar.setFill(new ImagePattern(new Image(file.getAbsolutePath())));

    }
}
