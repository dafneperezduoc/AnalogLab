package cl.duoc.analoglab.repository;

import cl.duoc.analoglab.config.DatabaseConnection;
import cl.duoc.analoglab.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClienteDAOImpl implements ClienteDAO {

    private static final String FIND_ALL =
            "SELECT id_cliente, nombre, telefono, correo FROM cliente";

    private static final String FIND_BY_ID =
            "SELECT id_cliente, nombre, telefono, correo "
                    + "FROM cliente WHERE id_cliente = ?";

    private static final String INSERT =
            "INSERT INTO cliente (nombre, telefono, correo) VALUES (?, ?, ?)";

    private static final String UPDATE =
            "UPDATE cliente SET nombre = ?, telefono = ?, correo = ? "
                    + "WHERE id_cliente = ?";

    private static final String DELETE =
            "DELETE FROM cliente WHERE id_cliente = ?";

    @Override
    public List<Cliente> findAll() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_ALL);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                clientes.add(mapCliente(resultSet));
            }
        }

        return clientes;
    }

    @Override
    public Optional<Cliente> findById(int idCliente) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_ID)) {

            statement.setInt(1, idCliente);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapCliente(resultSet));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public int save(Cliente cliente) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     INSERT, Statement.RETURN_GENERATED_KEYS)) {

            setClienteParameters(statement, cliente);
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int id = generatedKeys.getInt(1);
                    cliente.setIdCliente(id);
                    return id;
                }
            }
        }

        return 0;
    }

    @Override
    public boolean update(Cliente cliente) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE)) {

            setClienteParameters(statement, cliente);
            statement.setInt(4, cliente.getIdCliente());
            return statement.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int idCliente) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE)) {

            statement.setInt(1, idCliente);
            return statement.executeUpdate() > 0;
        }
    }

    private Cliente mapCliente(ResultSet resultSet) throws SQLException {
        return new Cliente(
                resultSet.getInt("id_cliente"),
                resultSet.getString("nombre"),
                resultSet.getString("telefono"),
                resultSet.getString("correo")
        );
    }

    private void setClienteParameters(
            PreparedStatement statement, Cliente cliente) throws SQLException {
        statement.setString(1, cliente.getNombre());
        statement.setString(2, cliente.getTelefono());
        statement.setString(3, cliente.getCorreo());
    }
}
