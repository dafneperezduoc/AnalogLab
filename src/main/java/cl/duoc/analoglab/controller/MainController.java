package cl.duoc.analoglab.controller;

import cl.duoc.analoglab.model.Cliente;
import cl.duoc.analoglab.model.ServicioFotografico;
import cl.duoc.analoglab.repository.ClienteRepository;
import cl.duoc.analoglab.repository.ServicioFotograficoRepository;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class MainController {

    @FXML
    private Label messageLabel;

    @FXML
    private TextField nombreField;

    @FXML
    private TextField telefonoField;

    @FXML
    private TextField correoField;

    @FXML
    private TableView<Cliente> clienteTable;

    @FXML
    private TableColumn<Cliente, Number> idColumn;

    @FXML
    private TableColumn<Cliente, String> nombreColumn;

    @FXML
    private TableColumn<Cliente, String> telefonoColumn;

    @FXML
    private TableColumn<Cliente, String> correoColumn;

    @FXML
    private Button actualizarButton;

    @FXML
    private TextField servicioNombreField;

    @FXML
    private TextField servicioDescripcionField;

    @FXML
    private TextField servicioPrecioField;

    @FXML
    private TableView<ServicioFotografico> servicioTable;

    @FXML
    private TableColumn<ServicioFotografico, Number> servicioIdColumn;

    @FXML
    private TableColumn<ServicioFotografico, String> servicioNombreColumn;

    @FXML
    private TableColumn<ServicioFotografico, String> servicioDescripcionColumn;

    @FXML
    private TableColumn<ServicioFotografico, String> servicioPrecioColumn;

    @FXML
    private Button actualizarServicioButton;

    private final ClienteRepository clienteRepository = new ClienteRepository();
    private final ServicioFotograficoRepository servicioRepository =
            new ServicioFotograficoRepository();
    private Cliente clienteSeleccionado;
    private ServicioFotografico servicioSeleccionado;

    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(cell ->
                new SimpleIntegerProperty(cell.getValue().getIdCliente()));
        nombreColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getNombre()));
        telefonoColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getTelefono()));
        correoColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getCorreo()));

        clienteTable.getSelectionModel().selectedItemProperty().addListener(
                (observable, anterior, actual) -> seleccionarCliente(actual));

        servicioIdColumn.setCellValueFactory(cell ->
                new SimpleIntegerProperty(cell.getValue().getIdServicio()));
        servicioNombreColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getNombre()));
        servicioDescripcionColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getDescripcion()));
        servicioPrecioColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getPrecio().toString()));

        servicioTable.getSelectionModel().selectedItemProperty().addListener(
                (observable, anterior, actual) -> seleccionarServicio(actual));

        cargarClientes();
        cargarServicios();
    }

    @FXML
    private void guardarCliente() {
        if (formularioInvalido()) {
            return;
        }

        try {
            Cliente cliente = new Cliente(
                    nombreField.getText().trim(),
                    telefonoField.getText().trim(),
                    correoField.getText().trim()
            );
            clienteRepository.save(cliente);
            cargarClientes();
            limpiarFormulario();
            mostrarMensaje("Cliente guardado correctamente.");
        } catch (SQLException exception) {
            mostrarError("No se pudo guardar el cliente.", exception);
        }
    }

    @FXML
    private void actualizarCliente() {
        if (clienteSeleccionado == null || formularioInvalido()) {
            mostrarMensaje("Selecciona un cliente para actualizar.");
            return;
        }

        try {
            clienteSeleccionado.setNombre(nombreField.getText().trim());
            clienteSeleccionado.setTelefono(telefonoField.getText().trim());
            clienteSeleccionado.setCorreo(correoField.getText().trim());
            clienteRepository.update(clienteSeleccionado);
            cargarClientes();
            limpiarFormulario();
            mostrarMensaje("Cliente actualizado correctamente.");
        } catch (SQLException exception) {
            mostrarError("No se pudo actualizar el cliente.", exception);
        }
    }

    @FXML
    private void eliminarCliente() {
        if (clienteSeleccionado == null) {
            mostrarMensaje("Selecciona un cliente para eliminar.");
            return;
        }

        try {
            clienteRepository.delete(clienteSeleccionado.getIdCliente());
            cargarClientes();
            limpiarFormulario();
            mostrarMensaje("Cliente eliminado correctamente.");
        } catch (SQLException exception) {
            mostrarError("No se pudo eliminar el cliente.", exception);
        }
    }

    @FXML
    private void limpiarFormulario() {
        clienteSeleccionado = null;
        clienteTable.getSelectionModel().clearSelection();
        nombreField.clear();
        telefonoField.clear();
        correoField.clear();
        actualizarButton.setDisable(true);
    }

    private void cargarClientes() {
        try {
            clienteTable.getItems().setAll(clienteRepository.findAll());
        } catch (SQLException exception) {
            mostrarError("No se pudieron cargar los clientes.", exception);
        }
    }

    private void seleccionarCliente(Cliente cliente) {
        clienteSeleccionado = cliente;
        if (cliente == null) {
            actualizarButton.setDisable(true);
            return;
        }

        nombreField.setText(cliente.getNombre());
        telefonoField.setText(cliente.getTelefono());
        correoField.setText(cliente.getCorreo());
        actualizarButton.setDisable(false);
    }

    private boolean formularioInvalido() {
        if (nombreField.getText().isBlank()) {
            mostrarMensaje("El nombre es obligatorio.");
            return true;
        }
        return false;
    }

    private void mostrarMensaje(String mensaje) {
        messageLabel.setText(mensaje);
    }

    private void mostrarError(String mensaje, Exception exception) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(mensaje);
        alert.setContentText(exception.getMessage());
        alert.showAndWait();
    }

    @FXML
    private void guardarServicio() {
        if (servicioInvalido()) {
            return;
        }

        try {
            ServicioFotografico servicio = new ServicioFotografico(
                    servicioNombreField.getText().trim(),
                    servicioDescripcionField.getText().trim(),
                    new java.math.BigDecimal(servicioPrecioField.getText().trim())
            );
            servicioRepository.save(servicio);
            cargarServicios();
            limpiarServicio();
            mostrarMensaje("Servicio guardado correctamente.");
        } catch (NumberFormatException exception) {
            mostrarMensaje("El precio debe ser un número válido.");
        } catch (SQLException exception) {
            mostrarError("No se pudo guardar el servicio.", exception);
        }
    }

    @FXML
    private void actualizarServicio() {
        if (servicioSeleccionado == null || servicioInvalido()) {
            mostrarMensaje("Selecciona un servicio para actualizar.");
            return;
        }

        try {
            servicioSeleccionado.setNombre(servicioNombreField.getText().trim());
            servicioSeleccionado.setDescripcion(servicioDescripcionField.getText().trim());
            servicioSeleccionado.setPrecio(
                    new java.math.BigDecimal(servicioPrecioField.getText().trim()));
            servicioRepository.update(servicioSeleccionado);
            cargarServicios();
            limpiarServicio();
            mostrarMensaje("Servicio actualizado correctamente.");
        } catch (NumberFormatException exception) {
            mostrarMensaje("El precio debe ser un número válido.");
        } catch (SQLException exception) {
            mostrarError("No se pudo actualizar el servicio.", exception);
        }
    }

    @FXML
    private void eliminarServicio() {
        if (servicioSeleccionado == null) {
            mostrarMensaje("Selecciona un servicio para eliminar.");
            return;
        }

        try {
            servicioRepository.delete(servicioSeleccionado.getIdServicio());
            cargarServicios();
            limpiarServicio();
            mostrarMensaje("Servicio eliminado correctamente.");
        } catch (SQLException exception) {
            mostrarError("No se pudo eliminar el servicio.", exception);
        }
    }

    @FXML
    private void limpiarServicio() {
        servicioSeleccionado = null;
        servicioTable.getSelectionModel().clearSelection();
        servicioNombreField.clear();
        servicioDescripcionField.clear();
        servicioPrecioField.clear();
        actualizarServicioButton.setDisable(true);
    }

    private void cargarServicios() {
        try {
            servicioTable.getItems().setAll(servicioRepository.findAll());
        } catch (SQLException exception) {
            mostrarError("No se pudieron cargar los servicios.", exception);
        }
    }

    private void seleccionarServicio(ServicioFotografico servicio) {
        servicioSeleccionado = servicio;
        if (servicio == null) {
            actualizarServicioButton.setDisable(true);
            return;
        }

        servicioNombreField.setText(servicio.getNombre());
        servicioDescripcionField.setText(servicio.getDescripcion());
        servicioPrecioField.setText(servicio.getPrecio().toString());
        actualizarServicioButton.setDisable(false);
    }

    private boolean servicioInvalido() {
        if (servicioNombreField.getText().isBlank()
                || servicioPrecioField.getText().isBlank()) {
            mostrarMensaje("El nombre y el precio son obligatorios.");
            return true;
        }
        return false;
    }
}
