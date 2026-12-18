package cl.duoc.analoglab.dao;

import cl.duoc.analoglab.model.Cliente;
import cl.duoc.analoglab.model.DetallePedido;
import cl.duoc.analoglab.model.MaterialFotografico;
import cl.duoc.analoglab.model.Pedido;
import cl.duoc.analoglab.model.ServicioFotografico;

import java.sql.SQLException;
import java.util.List;

public interface PedidoDAOInterface {

    List<Cliente> listarClientes() throws SQLException;

    List<ServicioFotografico> listarServicios() throws SQLException;

    List<MaterialFotografico> listarMaterialesDisponibles()
            throws SQLException;

    void guardarPedido(Pedido pedido, List<DetallePedido> detalles)
            throws SQLException;

    List<Pedido> listarPedidos() throws SQLException;

    List<DetallePedido> listarDetallesPorPedido(int idPedido)
            throws SQLException;
}

