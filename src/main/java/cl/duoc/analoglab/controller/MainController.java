package cl.duoc.analoglab.controller;

import cl.duoc.analoglab.model.Cliente;
import cl.duoc.analoglab.repository.ClienteRepository;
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

    private final ClienteRepository clienteRepository = new ClienteRepository();
    private Cliente clienteSeleccionado;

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

        cargarClientes();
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
}
