package cl.duoc.analoglab;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource("view/material-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        stage.setTitle("AnalogLab - Materiales fotográficos");
        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(650);
        stage.show();
    }
}
