package cl.duoc.analoglab.repository;

import cl.duoc.analoglab.config.DatabaseConnection;
import cl.duoc.analoglab.model.EstadoPedido;
import cl.duoc.analoglab.model.Pedido;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PedidoDAOImpl implements PedidoDAO {

    private static final String FIND_ALL =
            "SELECT id_pedido, id_cliente, fecha_recepcion, fecha_entrega, "
                    + "estado, observaciones FROM pedido";
    private static final String FIND_BY_ID =
            "SELECT id_pedido, id_cliente, fecha_recepcion, fecha_entrega, "
                    + "estado, observaciones FROM pedido WHERE id_pedido = ?";
    private static final String INSERT =
            "INSERT INTO pedido (id_cliente, fecha_recepcion, fecha_entrega, estado, "
                    + "observaciones) VALUES (?, ?, ?, ?, ?)";
    private static final String UPDATE =
            "UPDATE pedido SET id_cliente = ?, fecha_recepcion = ?, fecha_entrega = ?, "
                    + "estado = ?, observaciones = ? WHERE id_pedido = ?";
    private static final String DELETE =
            "DELETE FROM pedido WHERE id_pedido = ?";

    @Override
    public List<Pedido> findAll() throws SQLException {
        List<Pedido> pedidos = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                pedidos.add(mapPedido(resultSet));
            }
        }

        return pedidos;
    }

    @Override
    public Optional<Pedido> findById(int idPedido) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_ID)) {
            statement.setInt(1, idPedido);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapPedido(resultSet));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public int save(Pedido pedido) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     INSERT, Statement.RETURN_GENERATED_KEYS)) {
            setParameters(statement, pedido);
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int id = generatedKeys.getInt(1);
                    pedido.setIdPedido(id);
                    return id;
                }
            }
        }

        return 0;
    }

    @Override
    public boolean update(Pedido pedido) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE)) {
            setParameters(statement, pedido);
            statement.setInt(6, pedido.getIdPedido());
            return statement.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int idPedido) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE)) {
            statement.setInt(1, idPedido);
            return statement.executeUpdate() > 0;
        }
    }

    private Pedido mapPedido(ResultSet resultSet) throws SQLException {
        Date fechaRecepcion = resultSet.getDate("fecha_recepcion");
        Date fechaEntrega = resultSet.getDate("fecha_entrega");
        String estado = resultSet.getString("estado");

        return new Pedido(
                resultSet.getInt("id_pedido"),
                resultSet.getInt("id_cliente"),
                fechaRecepcion == null ? null : fechaRecepcion.toLocalDate(),
                fechaEntrega == null ? null : fechaEntrega.toLocalDate(),
                estado == null ? null : EstadoPedido.valueOf(estado),
                resultSet.getString("observaciones")
        );
    }

    private void setParameters(
            PreparedStatement statement, Pedido pedido) throws SQLException {
        statement.setInt(1, pedido.getIdCliente());
        statement.setDate(2, Date.valueOf(pedido.getFechaRecepcion()));

        if (pedido.getFechaEntrega() == null) {
            statement.setDate(3, null);
        } else {
            statement.setDate(3, Date.valueOf(pedido.getFechaEntrega()));
        }

        statement.setString(
                4, pedido.getEstado() == null ? null : pedido.getEstado().name());
        statement.setString(5, pedido.getObservaciones());
    }
}
