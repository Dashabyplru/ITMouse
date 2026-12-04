package com.example.cars;

import com.example.cars.DBconnection.DBHandle;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegisterController implements Initializable {

    boolean flag1;
    private DBHandle dbHandle;

    private Connection connection;
    private PreparedStatement preparedStatement;

    private Connection connection1;
    private PreparedStatement preparedStatement1;

    @FXML
    private TextField txName;
    @FXML
    private TextField txPassword;
    @FXML
    private ComboBox<String> txLocation;

    @FXML
    private ToggleGroup RadioButtonSelection;

    ObservableList<String> comboBoxlist = FXCollections.observableArrayList();
    @FXML
    private TextField txEmail;
    public Label lbHello;

    @FXML
    private MenuButton menuLang;

    Res manager;

    FilteredList<String> filteredItems = new FilteredList<String>(comboBoxlist, t -> true);

        @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        manager = Res.INSTANCE;
        dataChange();
        dbHandle = new DBHandle();
        Context.getInstance().setRegisterController(this);
        File file = new File("G:\\Java\\ProjectTwenty\\Cars\\src\\main\\resources\\com\\example\\cars\\countries.txt");
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String x = br.readLine();
            while(x != null){
                //System.out.println(x);
                comboBoxlist.add(x);
                x = br.readLine();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        txLocation.setItems(comboBoxlist);
        txLocation.getEditor().textProperty().addListener((obs, oldValue, newValue) -> {
            final TextField editor = txLocation.getEditor();
            if(editor.getText() != null){
                txLocation.show();
            }
            try{
                final String selected = txLocation.getSelectionModel().getSelectedItem();
                Platform.runLater(() -> {
                    if(selected == null || !selected.equals(editor.getText())){
                        filteredItems.setPredicate(item -> {

                            if(item.toUpperCase().startsWith(newValue.toUpperCase())){
                                return true;
                            }
                            else{
                                return false;
                            }
                        });
                    }
                });
            }
            catch (NullPointerException e){
                e.printStackTrace();
            }
            });
        txLocation.setItems(filteredItems);
        }

    private void dataChange() {
       lbHello.setText(manager.getString("label.lbHello"));
    }

    Error error;
    Locale locale;

    //Image image= new Image("resources/Pictures/icons8-carpool-48.png");
    public void btnSignUp(ActionEvent actionEvent) {
            String insert = "INSERT INTO personInfo(names,password,gender,location,imagePath,email) Values(?,?,?,?,?,?)";
            String error = "SELECT names from personInfo";
            try {
                connection1 =  HelloController.getConnection();
                preparedStatement1 = connection1.prepareStatement(error);
                ResultSet resultSet = preparedStatement1.executeQuery();
                boolean flag = true;
                while (resultSet.next()) {
                    if (resultSet.getString(1).equals(txName.getText())) {
                        System.out.println("AAAAAAAA");
                        flag = false;
                        break;
                    }
                }
                flag1 = demoMatcher();
                if (flag == true && flag1 == true) {
                    connection =  HelloController.getConnection();
                    preparedStatement = connection.prepareStatement(insert);
                    System.out.println(txLocation.getValue().toString());
                    preparedStatement.setString(1, txName.getText());
                    preparedStatement.setString(2, txPassword.getText());
                    preparedStatement.setString(3, getGender());
                    preparedStatement.setString(4, txLocation.getValue().toString());
                    preparedStatement.setString(5, "/com/example/cars/Pictures/icons8-carpool-48.png");
                    preparedStatement.setString(6, txEmail.getText());
                    preparedStatement.executeUpdate();

                }
                else{
                    Context.getInstance().error.call("Такой пользователь уже существует или проверьте правильность введенных данных");
                }
            }
            catch (SQLException e){
                e.printStackTrace();
            }
    }

    private String getGender() {
        RadioButton selection = (RadioButton) RadioButtonSelection.getSelectedToggle();
            return selection.getText();
    }
    public boolean demoMatcher(){
        Pattern p = Pattern.compile("\\w+@(gmail.com|mail.ru)");
        Matcher m = p.matcher(txEmail.getText());
        return m.matches();
    }

    public void en(ActionEvent actionEvent) {
        locale = new Locale("en","US");
        manager.changeResources(locale);
        dataChange();
    }

    public void be(ActionEvent actionEvent) {
        locale = new Locale("be","BY");
        manager.changeResources(locale);
        dataChange();
    }

    public void close(ActionEvent actionEvent) {
        Stage stage = (Stage) lbHello.getScene().getWindow();
        stage.close();
    }

    public void ru(ActionEvent actionEvent) {
        locale = new Locale("ru","RU");
        manager.changeResources(locale);
        dataChange();
    }


    //

}
