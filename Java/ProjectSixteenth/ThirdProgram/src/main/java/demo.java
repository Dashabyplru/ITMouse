import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

/*public class demo {
    public static void main(String[] args) throws IOException {
       /* Person person1 = new Person(12,"Alex",120);
        Person person2 = new Person(13,"Steve",130);
        Person person3 = new Person(14,"Dmitry",140);
        Person person4 = new Person(15,"Denis",150);
        Person person5 = new Person(16,"Zahar",160);
        Person[] persons = new Person[]{person1,person2,person3,person4,person5};

        FXMLLoader fxmlLoader = new FXMLLoader(PEOPLES.class.getResource("PEOPLES.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 650, 480);
        Stage stage = new Stage();
        stage.setTitle("Demo");
        stage.setScene(scene);
        stage.show();
        //String path = "peopleReport.txt";



    }
} */
public class demo extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(demo.class.getResource("PEOPLES.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 650, 480);
        stage.setTitle("Demo!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

