package cl.duoc.analoglab;

import cl.duoc.analoglab.dao.MaterialFotograficoDAO;
import cl.duoc.analoglab.dao.PedidoDAO;

import cl.duoc.analoglab.repository.MaterialFotograficoRepository;
import cl.duoc.analoglab.repository.PedidoRepository;

import cl.duoc.analoglab.controller.MaterialController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        // DAO de materiales
        MaterialFotograficoDAO materialDAO =
                new MaterialFotograficoDAO();

        // Repository de materiales
        MaterialFotograficoRepository materialRepository =
                new MaterialFotograficoRepository(materialDAO);

        // DAO de pedidos, reutilizando la interfaz del DAO de materiales
        PedidoDAO pedidoDAO = new PedidoDAO(materialDAO);

        // Repository de pedidos
        PedidoRepository pedidoRepository =
                new PedidoRepository(pedidoDAO);

        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource("view/material-view.fxml")
        );

        fxmlLoader.setControllerFactory(controllerClass -> {

            if (controllerClass == MaterialController.class) {
                return new MaterialController(
                        materialRepository,
                        pedidoRepository
                );
            }

            throw new IllegalStateException(
                    "Controlador no configurado: "
                            + controllerClass.getName()
            );
        });

        Scene scene = new Scene(fxmlLoader.load());

        stage.setTitle("AnalogLab - Materiales fotográficos");
        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(650);
        stage.show();
    }
}
