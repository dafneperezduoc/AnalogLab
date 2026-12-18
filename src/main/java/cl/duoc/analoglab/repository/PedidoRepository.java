package cl.duoc.analoglab.repository;

import cl.duoc.analoglab.dao.PedidoDAOInterface;
import cl.duoc.analoglab.model.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.SQLException;
import java.util.List;

public class PedidoRepository {

    private final PedidoDAOInterface dao;

    private final ObservableList<Pedido> pedidos =
            FXCollections.observableArrayList();

    private final ObservableList<Cliente> clientes =
            FXCollections.observableArrayList();

    private final ObservableList<ServicioFotografico> servicios =
            FXCollections.observableArrayList();

    private final ObservableList<MaterialFotografico> materialesDisponibles =
            FXCollections.observableArrayList();

    public PedidoRepository(PedidoDAOInterface dao) {
        this.dao = dao;
    }

    public ObservableList<Pedido> obtenerPedidos() {
        return pedidos;
    }

    public ObservableList<Cliente> obtenerClientes() {
        return clientes;
    }

    public ObservableList<ServicioFotografico> obtenerServicios() {
        return servicios;
    }

    public ObservableList<MaterialFotografico> obtenerMaterialesDisponibles() {
        return materialesDisponibles;
    }

    public void cargarClientes() throws SQLException {
        clientes.setAll(dao.listarClientes());
    }

    public void cargarServicios() throws SQLException {
        servicios.setAll(dao.listarServicios());
    }

    public void cargarMaterialesDisponibles() throws SQLException {
        materialesDisponibles.setAll(dao.listarMaterialesDisponibles());
    }

    public void cargarPedidos() throws SQLException {
        pedidos.setAll(dao.listarPedidos());
    }

    public void guardarPedido(Pedido pedido, List<DetallePedido> detalles)
            throws SQLException {

        dao.guardarPedido(pedido, detalles);

        cargarPedidos();
        cargarMaterialesDisponibles();
    }
    public List<DetallePedido> obtenerDetallesPorPedido(int idPedido)
            throws SQLException {

        return dao.listarDetallesPorPedido(idPedido);
    }
}
