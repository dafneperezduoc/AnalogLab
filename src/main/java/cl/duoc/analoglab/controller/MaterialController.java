package cl.duoc.analoglab.controller;

import cl.duoc.analoglab.model.*;
import cl.duoc.analoglab.repository.MaterialFotograficoRepository;
import cl.duoc.analoglab.repository.PedidoRepository;

import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class MaterialController {

    private final MaterialFotograficoRepository repository;
    private final PedidoRepository pedidoRepository;

    public MaterialController(
            MaterialFotograficoRepository repository,
            PedidoRepository pedidoRepository) {

        this.repository = repository;
        this.pedidoRepository = pedidoRepository;
    }

    @FXML private TableView<MaterialFotografico> tablaMateriales;
    @FXML private TableColumn<MaterialFotografico, Integer> colId;
    @FXML private TableColumn<MaterialFotografico, String> colMarca;
    @FXML private TableColumn<MaterialFotografico, String> colFormato;
    @FXML private TableColumn<MaterialFotografico, Integer> colISO;
    @FXML private TableColumn<MaterialFotografico, Integer> colExposiciones;
    @FXML private TableColumn<MaterialFotografico, String> colTipo;
    @FXML private TableColumn<MaterialFotografico, String> colEstado;

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtMarca;
    @FXML private ComboBox<FormatoPelicula> cmbFormato;
    @FXML private TextField txtISO;
    @FXML private TextField txtExposiciones;
    @FXML private ComboBox<String> cmbEstado;

    @FXML private Label lblCampo1;
    @FXML private Label lblCampo2;
    @FXML private TextField txtCampo1;
    @FXML private TextField txtCampo2;

    @FXML private ComboBox<String> cmbFiltroTipo;
    @FXML private ComboBox<String> cmbFiltroEstado;

    private FilteredList<MaterialFotografico> materialesFiltrados;

    private MaterialFotografico materialSeleccionado;

    @FXML
    public void initialize() {

        cmbTipo.setItems(FXCollections.observableArrayList(
                "Película Color",
                "Película Blanco y Negro"
        ));

        cmbFormato.setItems(FXCollections.observableArrayList(
                FormatoPelicula.values()
        ));

        cmbEstado.setItems(FXCollections.observableArrayList(
                "Disponible",
                "En proceso",
                "Procesado"
        ));

        cmbFiltroTipo.setItems(FXCollections.observableArrayList(
                "Todos",
                "Película Color",
                "Película Blanco y Negro"
        ));

        cmbFiltroEstado.setItems(FXCollections.observableArrayList(
                "Todos",
                "Disponible",
                "En proceso",
                "Procesado"
        ));

        cmbFiltroTipo.setValue("Todos");
        cmbFiltroEstado.setValue("Todos");

        materialesFiltrados = new FilteredList<>(
                repository.obtenerMateriales(),
                material -> true
        );

        configurarTabla();
        configurarSeleccion();
        actualizarCamposTipo();
        cargarMateriales();
    }

    private void configurarTabla() {

        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getIdMaterial()
                ).asObject()
        );

        colMarca.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getMarca()
                )
        );

        colFormato.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getFormato().name()
                )
        );

        colISO.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getSensibilidadISO()
                ).asObject()
        );

        colExposiciones.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getNumeroExposiciones()
                ).asObject()
        );

        colTipo.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        obtenerTipo(data.getValue())
                )
        );

        colEstado.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getEstado()
                )
        );

        tablaMateriales.setItems(materialesFiltrados);
    }

    private void configurarSeleccion() {

        tablaMateriales.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, anterior, seleccionado) -> {

                    if (seleccionado != null) {
                        materialSeleccionado = seleccionado;
                        cargarFormulario(seleccionado);
                    }
                });
    }

    private String obtenerTipo(MaterialFotografico material) {

        if (material instanceof PeliculaColor) {
            return "Película Color";
        }

        return "Película Blanco y Negro";
    }

    private void cargarFormulario(MaterialFotografico material) {

        txtMarca.setText(material.getMarca());
        cmbFormato.setValue(material.getFormato());
        txtISO.setText(String.valueOf(material.getSensibilidadISO()));

        txtExposiciones.setText(
                String.valueOf(material.getNumeroExposiciones())
        );

        cmbEstado.setValue(material.getEstado());

        cmbTipo.setValue(obtenerTipo(material));
        actualizarCamposTipo();

        if (material instanceof PeliculaColor pelicula) {

            txtCampo1.setText(pelicula.getProcesoColor());
            txtCampo2.setText(pelicula.getPerfilColor());

        } else if (material instanceof PeliculaBlancoNegro pelicula) {

            txtCampo1.setText(pelicula.getTipoEmulsion());
            txtCampo2.setText(pelicula.getReveladorRecomendado());
        }
    }

    @FXML
    private void actualizarCamposTipo() {

        String tipo = cmbTipo.getValue();

        if ("Película Color".equals(tipo)) {

            lblCampo1.setText("Proceso de color:");
            lblCampo2.setText("Perfil de color:");

            lblCampo1.setVisible(true);
            lblCampo2.setVisible(true);
            txtCampo1.setVisible(true);
            txtCampo2.setVisible(true);

        } else if ("Película Blanco y Negro".equals(tipo)) {

            lblCampo1.setText("Tipo de emulsión:");
            lblCampo2.setText("Revelador recomendado:");

            lblCampo1.setVisible(true);
            lblCampo2.setVisible(true);
            txtCampo1.setVisible(true);
            txtCampo2.setVisible(true);

        } else {

            lblCampo1.setVisible(false);
            lblCampo2.setVisible(false);
            txtCampo1.setVisible(false);
            txtCampo2.setVisible(false);
        }
    }

    @FXML
    private void guardarMaterial() {

        try {

            validarFormulario();

            MaterialFotografico material = crearMaterial(0);

            repository.guardar(material);

            mostrarMensaje("Material guardado correctamente.");
            filtrarMateriales();
            limpiarFormulario();

        } catch (NumberFormatException e) {

            mostrarError("ISO y exposiciones deben ser números enteros.");

        } catch (IllegalArgumentException e) {

            mostrarError(e.getMessage());

        } catch (SQLException e) {

            mostrarError("Error al guardar: " + e.getMessage());
        }
    }

    @FXML
    private void actualizarMaterial() {

        if (materialSeleccionado == null) {
            mostrarError("Selecciona un material de la tabla.");
            return;
        }

        try {

            validarFormulario();

            MaterialFotografico material =
                    crearMaterial(materialSeleccionado.getIdMaterial());

            repository.actualizar(material);

            mostrarMensaje("Material actualizado correctamente.");
            filtrarMateriales();
            limpiarFormulario();

        } catch (NumberFormatException e) {

            mostrarError("ISO y exposiciones deben ser números enteros.");

        } catch (IllegalArgumentException e) {

            mostrarError(e.getMessage());

        } catch (SQLException e) {

            mostrarError("Error al actualizar: " + e.getMessage());
        }
    }

    @FXML
    private void eliminarMaterial() {

        if (materialSeleccionado == null) {
            mostrarError("Selecciona un material de la tabla.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Eliminar material");
        confirmacion.setHeaderText("¿Eliminar el material seleccionado?");
        confirmacion.setContentText(materialSeleccionado.getMarca());

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK) {

            try {

                repository.eliminar(materialSeleccionado.getIdMaterial());

                mostrarMensaje("Material eliminado correctamente.");
                filtrarMateriales();
                limpiarFormulario();

            } catch (SQLException e) {

                mostrarError("No se pudo eliminar: " + e.getMessage());
            }
        }
    }

    private MaterialFotografico crearMaterial(int id) {

        String marca = txtMarca.getText().trim();
        FormatoPelicula formato = cmbFormato.getValue();
        int iso = Integer.parseInt(txtISO.getText().trim());

        int exposiciones = Integer.parseInt(
                txtExposiciones.getText().trim()
        );

        String estado = cmbEstado.getValue();

        if ("Película Color".equals(cmbTipo.getValue())) {

            return new PeliculaColor(
                    id, marca, formato, iso, exposiciones, estado,
                    txtCampo1.getText().trim(),
                    txtCampo2.getText().trim()
            );

        } else {

            return new PeliculaBlancoNegro(
                    id, marca, formato, iso, exposiciones, estado,
                    txtCampo1.getText().trim(),
                    txtCampo2.getText().trim()
            );
        }
    }

    private void validarFormulario() {

        if (cmbTipo.getValue() == null ||
                txtMarca.getText().isBlank() ||
                cmbFormato.getValue() == null ||
                txtISO.getText().isBlank() ||
                txtExposiciones.getText().isBlank() ||
                cmbEstado.getValue() == null ||
                txtCampo1.getText().isBlank() ||
                txtCampo2.getText().isBlank()) {

            throw new IllegalArgumentException(
                    "Completa todos los campos del formulario."
            );
        }

        int iso = Integer.parseInt(txtISO.getText().trim());

        int exposiciones = Integer.parseInt(
                txtExposiciones.getText().trim()
        );

        if (iso <= 0 || exposiciones <= 0) {
            throw new IllegalArgumentException(
                    "ISO y exposiciones deben ser mayores que cero."
            );
        }
    }

    @FXML
    private void cargarMateriales() {

        try {

            repository.cargarTodos();
            filtrarMateriales();

        } catch (SQLException e) {

            mostrarError("Error al cargar materiales: " + e.getMessage());
        }
    }

    @FXML
    private void filtrarMateriales() {

        if (materialesFiltrados == null) {
            return;
        }

        String tipo = cmbFiltroTipo.getValue();
        String estado = cmbFiltroEstado.getValue();

        materialesFiltrados.setPredicate(material -> {

            boolean coincideTipo =
                    tipo == null || tipo.equals("Todos") ||
                            obtenerTipo(material).equals(tipo);

            boolean coincideEstado =
                    estado == null || estado.equals("Todos") ||
                            material.getEstado().equals(estado);

            return coincideTipo && coincideEstado;
        });
    }

    @FXML
    private void limpiarFormulario() {

        materialSeleccionado = null;
        tablaMateriales.getSelectionModel().clearSelection();

        cmbTipo.setValue("Película Color");
        txtMarca.clear();
        cmbFormato.setValue(null);
        txtISO.clear();
        txtExposiciones.clear();
        cmbEstado.setValue(null);
        txtCampo1.clear();
        txtCampo2.clear();

        actualizarCamposTipo();
    }

    private void mostrarMensaje(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("AnalogLab");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void mostrarError(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("AnalogLab");
        alerta.setHeaderText("Ha ocurrido un problema");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    @FXML
    private void abrirVentanaPedidos() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/cl/duoc/analoglab/view/pedido-view.fxml"
                    )
            );

            loader.setControllerFactory(controllerClass -> {

                if (controllerClass == PedidoController.class) {
                    return new PedidoController(pedidoRepository);
                }

                throw new IllegalStateException(
                        "Controlador no reconocido: "
                                + controllerClass.getName()
                );
            });

            Stage ventanaPedidos = new Stage();
            ventanaPedidos.setTitle("AnalogLab - Gestión de pedidos");

            ventanaPedidos.setScene(
                    new Scene(loader.load(), 1100, 800)
            );

            ventanaPedidos.show();

        } catch (IOException e) {

            mostrarError(
                    "No se pudo abrir la ventana de pedidos: "
                            + e.getMessage()
            );
        }
    }
}
