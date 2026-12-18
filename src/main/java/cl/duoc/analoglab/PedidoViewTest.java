package cl.duoc.analoglab;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PedidoViewTest extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/cl/duoc/analoglab/view/pedido-view.fxml"
                )
        );

        Scene scene = new Scene(loader.load(), 1100, 800);

        stage.setTitle("AnalogLab - Gestión de pedidos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}