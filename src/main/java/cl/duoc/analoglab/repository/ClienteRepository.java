package cl.duoc.analoglab.repository;

import cl.duoc.analoglab.model.Cliente;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ClienteRepository {

    private final ClienteDAO clienteDAO;

    public ClienteRepository() {
        this(new ClienteDAOImpl());
    }

    public ClienteRepository(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    public List<Cliente> findAll() throws SQLException {
        return clienteDAO.findAll();
    }

    public Optional<Cliente> findById(int idCliente) throws SQLException {
        return clienteDAO.findById(idCliente);
    }

    public int save(Cliente cliente) throws SQLException {
        return clienteDAO.save(cliente);
    }

    public boolean update(Cliente cliente) throws SQLException {
        return clienteDAO.update(cliente);
    }

    public boolean delete(int idCliente) throws SQLException {
        return clienteDAO.delete(idCliente);
    }
}
