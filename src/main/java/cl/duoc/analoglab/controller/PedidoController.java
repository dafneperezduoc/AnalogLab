package cl.duoc.analoglab.controller;

import cl.duoc.analoglab.dao.PedidoDAO;
import cl.duoc.analoglab.model.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.util.StringConverter;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PedidoController {

    @FXML private ComboBox<Cliente> comboCliente;
    @FXML private ComboBox<MaterialFotografico> comboMaterial;
    @FXML private ComboBox<String> comboEstado;

    @FXML private DatePicker fechaRecepcion;
    @FXML private DatePicker fechaEntrega;

    @FXML private TextArea txtObservaciones;

    @FXML private VBox contenedorServicios;
    @FXML private Label lblTotal;

    @FXML private TableView<Pedido> tablaPedidos;
    @FXML private TableColumn<Pedido, Integer> colId;
    @FXML private TableColumn<Pedido, String> colCliente;
    @FXML private TableColumn<Pedido, String> colMaterial;
    @FXML private TableColumn<Pedido, String> colFecha;
    @FXML private TableColumn<Pedido, String> colEstado;

    private final PedidoDAO pedidoDAO = new PedidoDAO();

    private final List<ServicioSeleccionable> serviciosSeleccionables =
            new ArrayList<>();

    @FXML
    public void initialize() {

        configurarTabla();
        configurarCombos();

        fechaRecepcion.setValue(LocalDate.now());

        cargarDatos();
        cargarPedidos();
    }

    private void configurarTabla() {

        colId.setCellValueFactory(dato ->
                new ReadOnlyObjectWrapper<>(dato.getValue().getIdPedido()));

        colCliente.setCellValueFactory(dato ->
                new ReadOnlyStringWrapper(
                        dato.getValue().getCliente().getNombre()));

        colMaterial.setCellValueFactory(dato ->
                new ReadOnlyStringWrapper(
                        dato.getValue().getMaterial().getMarca()));

        colFecha.setCellValueFactory(dato ->
                new ReadOnlyStringWrapper(
                        dato.getValue().getFechaRecepcion().toString()));

        colEstado.setCellValueFactory(dato ->
                new ReadOnlyStringWrapper(dato.getValue().getEstado()));
    }

    private void configurarCombos() {

        comboEstado.getItems().setAll(
                "RECIBIDO",
                "EN_PROCESO",
                "LISTO",
                "ENTREGADO"
        );

        comboEstado.setValue("RECIBIDO");

        comboCliente.setConverter(new StringConverter<>() {
            @Override
            public String toString(Cliente cliente) {
                return cliente == null ? "" : cliente.getNombre();
            }

            @Override
            public Cliente fromString(String texto) {
                return null;
            }
        });

        comboMaterial.setConverter(new StringConverter<>() {
            @Override
            public String toString(MaterialFotografico material) {
                return material == null ? "" :
                        material.getMarca() + " - " + material.getFormato();
            }

            @Override
            public MaterialFotografico fromString(String texto) {
                return null;
            }
        });
    }

    private void cargarDatos() {

        try {

            comboCliente.setItems(
                    FXCollections.observableArrayList(
                            pedidoDAO.listarClientes()));

            comboMaterial.setItems(
                    FXCollections.observableArrayList(
                            pedidoDAO.listarMaterialesDisponibles()));

            cargarServicios();

        } catch (SQLException e) {

            mostrarError("No se pudieron cargar los datos: " + e.getMessage());
        }
    }

    private void cargarServicios() throws SQLException {

        contenedorServicios.getChildren().clear();
        serviciosSeleccionables.clear();

        List<ServicioFotografico> servicios = pedidoDAO.listarServicios();

        for (ServicioFotografico servicio : servicios) {

            CheckBox checkBox = new CheckBox(
                    servicio.getNombre() + " - $" + servicio.getPrecio());

            Spinner<Integer> cantidad = new Spinner<>(
                    1, 100, 1);

            cantidad.setDisable(true);
            cantidad.setPrefWidth(85);

            checkBox.selectedProperty().addListener(
                    (observable, anterior, seleccionado) -> {
                        cantidad.setDisable(!seleccionado);
                        actualizarTotal();
                    });

            cantidad.valueProperty().addListener(
                    (observable, anterior, nuevo) -> actualizarTotal());

            HBox fila = new HBox(12, checkBox, cantidad);

            contenedorServicios.getChildren().add(fila);

            serviciosSeleccionables.add(
                    new ServicioSeleccionable(servicio, checkBox, cantidad));
        }
    }

    private void actualizarTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (ServicioSeleccionable seleccion : serviciosSeleccionables) {

            if (seleccion.checkBox.isSelected()) {

                BigDecimal subtotal = seleccion.servicio.getPrecio()
                        .multiply(BigDecimal.valueOf(
                                seleccion.cantidad.getValue()));

                total = total.add(subtotal);
            }
        }

        lblTotal.setText("Total: $" + total);
    }

    @FXML
    private void registrarPedido() {

        Cliente cliente = comboCliente.getValue();
        MaterialFotografico material = comboMaterial.getValue();

        LocalDate recepcion = fechaRecepcion.getValue();
        LocalDate entrega = fechaEntrega.getValue();

        if (cliente == null || material == null || recepcion == null) {
            mostrarError("Selecciona un cliente, un material y la fecha de recepción.");
            return;
        }

        if (entrega != null && entrega.isBefore(recepcion)) {
            mostrarError("La fecha de entrega no puede ser anterior a la recepción.");
            return;
        }

        List<DetallePedido> detalles = new ArrayList<>();

        for (ServicioSeleccionable seleccion : serviciosSeleccionables) {

            if (seleccion.checkBox.isSelected()) {

                int cantidad = seleccion.cantidad.getValue();

                BigDecimal subtotal = seleccion.servicio.getPrecio()
                        .multiply(BigDecimal.valueOf(cantidad));

                detalles.add(new DetallePedido(
                        0,
                        cantidad,
                        subtotal,
                        null,
                        seleccion.servicio
                ));
            }
        }

        if (detalles.isEmpty()) {
            mostrarError("Selecciona al menos un servicio fotográfico.");
            return;
        }

        Pedido pedido = new Pedido(
                0,
                recepcion,
                entrega,
                comboEstado.getValue(),
                txtObservaciones.getText(),
                cliente,
                material
        );

        try {

            pedidoDAO.guardarPedido(pedido, detalles);

            mostrarInformacion(
                    "Pedido #" + pedido.getIdPedido() + " registrado correctamente.");

            cargarDatos();
            cargarPedidos();
            limpiarFormulario();

        } catch (SQLException e) {

            mostrarError("No se pudo registrar el pedido: " + e.getMessage());
        }
    }

    @FXML
    private void cargarPedidos() {

        try {

            ObservableList<Pedido> pedidos =
                    FXCollections.observableArrayList(
                            pedidoDAO.listarPedidos());

            tablaPedidos.setItems(pedidos);

        } catch (SQLException e) {

            mostrarError("No se pudieron cargar los pedidos: " + e.getMessage());
        }
    }

    @FXML
    private void limpiarFormulario() {

        comboCliente.setValue(null);
        comboMaterial.setValue(null);

        fechaRecepcion.setValue(LocalDate.now());
        fechaEntrega.setValue(null);

        comboEstado.setValue("RECIBIDO");
        txtObservaciones.clear();

        for (ServicioSeleccionable seleccion : serviciosSeleccionables) {
            seleccion.checkBox.setSelected(false);
            seleccion.cantidad.getValueFactory().setValue(1);
        }

        actualizarTotal();
    }

    private void mostrarError(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void mostrarInformacion(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("AnalogLab");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private static class ServicioSeleccionable {

        private final ServicioFotografico servicio;
        private final CheckBox checkBox;
        private final Spinner<Integer> cantidad;

        private ServicioSeleccionable(
                ServicioFotografico servicio,
                CheckBox checkBox,
                Spinner<Integer> cantidad) {

            this.servicio = servicio;
            this.checkBox = checkBox;
            this.cantidad = cantidad;
        }
    }
}
