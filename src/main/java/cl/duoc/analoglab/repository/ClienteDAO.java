package cl.duoc.analoglab.repository;

import cl.duoc.analoglab.model.Cliente;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ClienteDAO {

    List<Cliente> findAll() throws SQLException;

    Optional<Cliente> findById(int idCliente) throws SQLException;

    int save(Cliente cliente) throws SQLException;

    boolean update(Cliente cliente) throws SQLException;

    boolean delete(int idCliente) throws SQLException;
}
