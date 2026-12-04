package com.example.cars;

import com.example.cars.DBconnection.DBHandle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class HelloController implements Initializable{
    @FXML
    public TextField tfName;

    private DBHandle dbHandle;

    static Connection connection;



    public static Connection getConnection() {
        return connection;
    }

    private PreparedStatement preparedStatement;

    private PreparedStatement preparedStatement1;
    @FXML
    public TextField tfPassword;
    public void register(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("register.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 750, 530);
        Stage stage = new Stage();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    Error error;

    ResultSet resultSet1;

    String path;

    public void Login(ActionEvent actionEvent) throws SQLException {
        String insert = "SELECT password FROM personInfo WHERE names = \"" + tfName.getText() + "\"";
        String a = "SELECT imagePath FROM personInfo WHERE names = \"" + tfName.getText() + "\"";
        preparedStatement = connection.prepareStatement(insert);
        preparedStatement1 = connection.prepareStatement(a);
        try{
            Stage primaryStage = new Stage();
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet1 = preparedStatement1.executeQuery();
            path = resultSet1.getString(1);
            System.out.println(path);
            String nameBD = resultSet.getString(1);
            System.out.println(nameBD);
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/cars/Homepage.fxml"));
            primaryStage.setTitle("Homepage");
            primaryStage.setResizable(false);
            primaryStage.setMaxHeight(480);
            primaryStage.setMaxWidth(450);
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
        }
        catch (SQLException e){
            error.call("Проверьте правильность введенных данных");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        dbHandle = new DBHandle();
        Context.getInstance().setHelloController(this);
        error = Context.getInstance().getError();
        connection = dbHandle.getDbConnection();
    }


    public Error getError() {
        return error;
    }

    public ResultSet getResultSet1() {
        return resultSet1;
    }
}
