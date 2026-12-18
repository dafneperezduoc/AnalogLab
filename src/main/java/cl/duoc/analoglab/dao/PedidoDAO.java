package cl.duoc.analoglab.dao;

import cl.duoc.analoglab.config.DatabaseConnection;
import cl.duoc.analoglab.model.Cliente;
import cl.duoc.analoglab.model.DetallePedido;
import cl.duoc.analoglab.model.MaterialFotografico;
import cl.duoc.analoglab.model.Pedido;
import cl.duoc.analoglab.model.ServicioFotografico;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO implements PedidoDAOInterface {

    private final MaterialFotograficoDAOInterface materialDAO;

    public PedidoDAO(MaterialFotograficoDAOInterface materialDAO) {
        this.materialDAO = materialDAO;
    }

    public List<Cliente> listarClientes() throws SQLException {

        List<Cliente> clientes = new ArrayList<>();

        String sql = """
                SELECT id_cliente, nombre, telefono, correo
                FROM cliente
                ORDER BY nombre
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {

                Cliente cliente = new Cliente(
                        resultado.getInt("id_cliente"),
                        resultado.getString("nombre"),
                        resultado.getString("telefono"),
                        resultado.getString("correo")
                );

                clientes.add(cliente);
            }
        }

        return clientes;
    }

    public List<ServicioFotografico> listarServicios() throws SQLException {

        List<ServicioFotografico> servicios = new ArrayList<>();

        String sql = """
                SELECT id_servicio, nombre, descripcion, precio
                FROM servicio_fotografico
                ORDER BY nombre
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {

                ServicioFotografico servicio = new ServicioFotografico(
                        resultado.getInt("id_servicio"),
                        resultado.getString("nombre"),
                        resultado.getString("descripcion"),
                        resultado.getBigDecimal("precio")
                );

                servicios.add(servicio);
            }
        }

        return servicios;
    }

    public List<MaterialFotografico> listarMaterialesDisponibles()
            throws SQLException {

        List<MaterialFotografico> materiales = materialDAO.listarTodos();

        List<Integer> materialesAsignados = new ArrayList<>();

        String sql = "SELECT id_material FROM pedido";

        try (Connection conexion = DatabaseConnection.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                materialesAsignados.add(resultado.getInt("id_material"));
            }
        }

        return materiales.stream()
                .filter(material ->
                        "Disponible".equalsIgnoreCase(material.getEstado())
                                && !materialesAsignados.contains(material.getIdMaterial()))
                .toList();
    }

    public void guardarPedido(Pedido pedido, List<DetallePedido> detalles)
            throws SQLException {

        String sqlPedido = """
                INSERT INTO pedido
                (fecha_recepcion, fecha_entrega, estado, observaciones, id_cliente, id_material)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        String sqlDetalle = """
                INSERT INTO detalle_pedido
                (cantidad, subtotal, id_pedido, id_servicio)
                VALUES (?, ?, ?, ?)
                """;

        String sqlMaterial = """
                UPDATE material_fotografico
                SET estado = ?
                WHERE id_material = ? AND estado = 'Disponible'
                """;

        String estadoMaterial = switch (pedido.getEstado()) {
            case "RECIBIDO", "EN_PROCESO" -> "En proceso";
            case "LISTO", "ENTREGADO" -> "Procesado";
            default -> throw new SQLException(
                    "Estado de pedido no válido: " + pedido.getEstado()
            );
        };

        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                // Registrar pedido
                int idPedidoGenerado;

                try (PreparedStatement statement = connection.prepareStatement(
                        sqlPedido, Statement.RETURN_GENERATED_KEYS)) {

                    statement.setDate(1, Date.valueOf(pedido.getFechaRecepcion()));

                    if (pedido.getFechaEntrega() != null) {
                        statement.setDate(2, Date.valueOf(pedido.getFechaEntrega()));
                    } else {
                        statement.setNull(2, java.sql.Types.DATE);
                    }

                    statement.setString(3, pedido.getEstado());
                    statement.setString(4, pedido.getObservaciones());
                    statement.setInt(5, pedido.getCliente().getIdCliente());
                    statement.setInt(6, pedido.getMaterial().getIdMaterial());

                    statement.executeUpdate();

                    try (ResultSet resultado = statement.getGeneratedKeys()) {

                        if (!resultado.next()) {
                            throw new SQLException("No se pudo obtener el ID del pedido.");
                        }

                        idPedidoGenerado = resultado.getInt(1);
                    }
                }

                // Registrar servicios del pedido
                try (PreparedStatement statement = connection.prepareStatement(sqlDetalle)) {

                    for (DetallePedido detalle : detalles) {

                        statement.setInt(1, detalle.getCantidad());
                        statement.setBigDecimal(2, detalle.getSubtotal());
                        statement.setInt(3, idPedidoGenerado);
                        statement.setInt(4, detalle.getServicio().getIdServicio());

                        statement.addBatch();
                    }

                    statement.executeBatch();
                }

                // Cambiar estado del material
                try (PreparedStatement statement = connection.prepareStatement(sqlMaterial)) {

                    statement.setString(1, estadoMaterial);
                    statement.setInt(2, pedido.getMaterial().getIdMaterial());

                    int filas = statement.executeUpdate();

                    if (filas == 0) {
                        throw new SQLException(
                                "El material ya no está disponible para otro pedido."
                        );
                    }
                }

                connection.commit();

                pedido.setIdPedido(idPedidoGenerado);

            } catch (SQLException | RuntimeException e) {

                connection.rollback();
                throw e;

            } finally {

                connection.setAutoCommit(true);
            }
        }
    }

    public List<Pedido> listarPedidos() throws SQLException {

        List<Pedido> pedidos = new ArrayList<>();

        String sql = """
                SELECT
                    p.id_pedido,
                    p.fecha_recepcion,
                    p.fecha_entrega,
                    p.estado,
                    p.observaciones,
                    c.id_cliente,
                    c.nombre,
                    c.telefono,
                    c.correo,
                    m.id_material
                FROM pedido p
                INNER JOIN cliente c ON p.id_cliente = c.id_cliente
                INNER JOIN material_fotografico m ON p.id_material = m.id_material
                ORDER BY p.id_pedido DESC
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            List<MaterialFotografico> materiales = materialDAO.listarTodos();

            while (resultado.next()) {

                Cliente cliente = new Cliente(
                        resultado.getInt("id_cliente"),
                        resultado.getString("nombre"),
                        resultado.getString("telefono"),
                        resultado.getString("correo")
                );

                int idMaterial = resultado.getInt("id_material");

                MaterialFotografico material = materiales.stream()
                        .filter(m -> m.getIdMaterial() == idMaterial)
                        .findFirst()
                        .orElse(null);

                Pedido pedido = new Pedido(
                        resultado.getInt("id_pedido"),
                        resultado.getDate("fecha_recepcion").toLocalDate(),
                        resultado.getDate("fecha_entrega") != null
                                ? resultado.getDate("fecha_entrega").toLocalDate()
                                : null,
                        resultado.getString("estado"),
                        resultado.getString("observaciones"),
                        cliente,
                        material
                );

                pedidos.add(pedido);
            }
        }

        return pedidos;
    }

    @Override
    public List<DetallePedido> listarDetallesPorPedido(int idPedido)
            throws SQLException {

        List<DetallePedido> detalles = new ArrayList<>();

        String sql = """
            SELECT
                dp.id_detalle,
                dp.cantidad,
                dp.subtotal,
                s.id_servicio,
                s.nombre,
                s.descripcion,
                s.precio
            FROM detalle_pedido dp
            INNER JOIN servicio_fotografico s
                ON dp.id_servicio = s.id_servicio
            WHERE dp.id_pedido = ?
            ORDER BY dp.id_detalle
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, idPedido);

            try (ResultSet resultado = statement.executeQuery()) {

                while (resultado.next()) {

                    ServicioFotografico servicio = new ServicioFotografico(
                            resultado.getInt("id_servicio"),
                            resultado.getString("nombre"),
                            resultado.getString("descripcion"),
                            resultado.getBigDecimal("precio")
                    );

                    DetallePedido detalle = new DetallePedido(
                            resultado.getInt("id_detalle"),
                            resultado.getInt("cantidad"),
                            resultado.getBigDecimal("subtotal"),
                            null,
                            servicio
                    );

                    detalles.add(detalle);
                }
            }
        }

        return detalles;
    }
}
