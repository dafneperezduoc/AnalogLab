package cl.duoc.analoglab.repository;

import cl.duoc.analoglab.model.Pedido;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class PedidoRepository {

    private final PedidoDAO pedidoDAO;

    public PedidoRepository() {
        this(new PedidoDAOImpl());
    }

    public PedidoRepository(PedidoDAO pedidoDAO) {
        this.pedidoDAO = pedidoDAO;
    }

    public List<Pedido> findAll() throws SQLException {
        return pedidoDAO.findAll();
    }

    public Optional<Pedido> findById(int idPedido) throws SQLException {
        return pedidoDAO.findById(idPedido);
    }

    public int save(Pedido pedido) throws SQLException {
        return pedidoDAO.save(pedido);
    }

    public boolean update(Pedido pedido) throws SQLException {
        return pedidoDAO.update(pedido);
    }

    public boolean delete(int idPedido) throws SQLException {
        return pedidoDAO.delete(idPedido);
    }
}
