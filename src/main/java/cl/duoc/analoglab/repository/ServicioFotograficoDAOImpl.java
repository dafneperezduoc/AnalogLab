package cl.duoc.analoglab.repository;

import cl.duoc.analoglab.config.DatabaseConnection;
import cl.duoc.analoglab.model.ServicioFotografico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ServicioFotograficoDAOImpl implements ServicioFotograficoDAO {

    private static final String FIND_ALL =
            "SELECT id_servicio, nombre, descripcion, precio "
                    + "FROM servicio_fotografico";
    private static final String FIND_BY_ID =
            "SELECT id_servicio, nombre, descripcion, precio "
                    + "FROM servicio_fotografico WHERE id_servicio = ?";
    private static final String INSERT =
            "INSERT INTO servicio_fotografico (nombre, descripcion, precio) "
                    + "VALUES (?, ?, ?)";
    private static final String UPDATE =
            "UPDATE servicio_fotografico SET nombre = ?, descripcion = ?, precio = ? "
                    + "WHERE id_servicio = ?";
    private static final String DELETE =
            "DELETE FROM servicio_fotografico WHERE id_servicio = ?";

    @Override
    public List<ServicioFotografico> findAll() throws SQLException {
        List<ServicioFotografico> servicios = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                servicios.add(mapServicio(resultSet));
            }
        }

        return servicios;
    }

    @Override
    public Optional<ServicioFotografico> findById(int idServicio) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_ID)) {
            statement.setInt(1, idServicio);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapServicio(resultSet));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public int save(ServicioFotografico servicio) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     INSERT, Statement.RETURN_GENERATED_KEYS)) {
            setParameters(statement, servicio);
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int id = generatedKeys.getInt(1);
                    servicio.setIdServicio(id);
                    return id;
                }
            }
        }

        return 0;
    }

    @Override
    public boolean update(ServicioFotografico servicio) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE)) {
            setParameters(statement, servicio);
            statement.setInt(4, servicio.getIdServicio());
            return statement.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int idServicio) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE)) {
            statement.setInt(1, idServicio);
            return statement.executeUpdate() > 0;
        }
    }

    private ServicioFotografico mapServicio(ResultSet resultSet) throws SQLException {
        return new ServicioFotografico(
                resultSet.getInt("id_servicio"),
                resultSet.getString("nombre"),
                resultSet.getString("descripcion"),
                resultSet.getBigDecimal("precio")
        );
    }

    private void setParameters(
            PreparedStatement statement, ServicioFotografico servicio) throws SQLException {
        statement.setString(1, servicio.getNombre());
        statement.setString(2, servicio.getDescripcion());
        statement.setBigDecimal(3, servicio.getPrecio());
    }
}
