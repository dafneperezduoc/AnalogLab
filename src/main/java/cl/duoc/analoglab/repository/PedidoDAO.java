package cl.duoc.analoglab.repository;

import cl.duoc.analoglab.model.Pedido;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface PedidoDAO {

    List<Pedido> findAll() throws SQLException;

    Optional<Pedido> findById(int idPedido) throws SQLException;

    int save(Pedido pedido) throws SQLException;

    boolean update(Pedido pedido) throws SQLException;

    boolean delete(int idPedido) throws SQLException;
}
