import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Window;

import java.io.File;
import java.io.IOException;

public class PEOPLES {
    @FXML
    private TextField name;
    @FXML
    private Label lbAge;

    @FXML
    private TextField age;
    @FXML
    private TextField height;

    File file;


    public void openPath(){
        Window window = lbAge.getScene().getWindow();
        FileChooser fileChooser = new FileChooser();
        file = fileChooser.showOpenDialog(window);
    }


    public void Save(ActionEvent actionEvent) throws IOException {
        Person person = new Person(age.getText(),name.getText(),height.getText());
        //person.printInfo(file.getPath(),person);

    }
}
