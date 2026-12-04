package com.example.filmscontroller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Window;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class FilmsController implements Initializable {

    @FXML
    private TextField txName;
    @FXML
    private CheckBox cbDrama;

    @FXML
    private CheckBox cbHitman;

    @FXML
    private CheckBox cbComedy;

    @FXML
    private CheckBox cbFantasy;

    @FXML
    private CheckBox cbThriller;

    public FilmsController() throws FileNotFoundException {
    }

    File file;
    public void OpenPath() throws FileNotFoundException {
        FileChooser fileChooser = new FileChooser();
        Window window = cbDrama.getScene().getWindow();
        file = fileChooser.showOpenDialog(window);
        pw = new PrintWriter(file);
    }
    CheckBox[] checkBoxes;

    List<String> genre = new ArrayList<>();
    public void Save(ActionEvent actionEvent) throws IOException {
        for(CheckBox e : checkBoxes){
            if(e.isSelected()){
                System.out.println(e.getText());
                genre.add(e.getText());
            }
        }
        try {
            Films films = new Films(txName.getText(), genre);
            pw.write("Название : "+films.getName());
            pw.print("\n");
            pw.write("Жанр :");
            for(String t : genre){
                pw.write(t);
                pw.print("\n");
            }
            pw.flush();
        }
        catch(NullPointerException e){
            Error error = new Error();
            error.call("Ошибка!!!");
        }

    }


    private PrintWriter pw ;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        checkBoxes  = new CheckBox[]{cbDrama,cbHitman,cbComedy,cbFantasy,cbThriller};
    }

    public TextField getTxName() {
        return txName;
    }
}