package cl.duoc.analoglab.dao;

import cl.duoc.analoglab.config.DatabaseConnection;
import cl.duoc.analoglab.model.FormatoPelicula;
import cl.duoc.analoglab.model.MaterialFotografico;
import cl.duoc.analoglab.model.PeliculaBlancoNegro;
import cl.duoc.analoglab.model.PeliculaColor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class MaterialFotograficoDAO implements MaterialFotograficoDAOInterface {

    public List<MaterialFotografico> listarTodos() throws SQLException {

        List<MaterialFotografico> materiales = new ArrayList<>();

        String sql = """
                SELECT
                    m.id_material,
                    m.marca,
                    m.formato,
                    m.sensibilidad_iso,
                    m.numero_exposiciones,
                    m.estado,
                    m.tipo_material,
                    pc.proceso_color,
                    pc.perfil_color,
                    pbn.tipo_emulsion,
                    pbn.revelador_recomendado
                FROM material_fotografico m
                LEFT JOIN pelicula_color pc
                    ON m.id_material = pc.id_material
                LEFT JOIN pelicula_blanco_negro pbn
                    ON m.id_material = pbn.id_material
                ORDER BY m.id_material
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {

                int id = resultado.getInt("id_material");
                String marca = resultado.getString("marca");
                FormatoPelicula formato = FormatoPelicula.valueOf(
                        resultado.getString("formato")
                );
                int iso = resultado.getInt("sensibilidad_iso");
                int exposiciones = resultado.getInt("numero_exposiciones");
                String estado = resultado.getString("estado");

                String tipo = resultado.getString("tipo_material");

                if ("PeliculaColor".equals(tipo)) {

                    materiales.add(new PeliculaColor(
                            id,
                            marca,
                            formato,
                            iso,
                            exposiciones,
                            estado,
                            resultado.getString("proceso_color"),
                            resultado.getString("perfil_color")
                    ));

                } else if ("PeliculaBlancoNegro".equals(tipo)) {

                    materiales.add(new PeliculaBlancoNegro(
                            id,
                            marca,
                            formato,
                            iso,
                            exposiciones,
                            estado,
                            resultado.getString("tipo_emulsion"),
                            resultado.getString("revelador_recomendado")
                    ));
                }
            }
        }

        return materiales;
    }



    public void guardar(MaterialFotografico material) throws SQLException {

        String sqlMaterial = """
            INSERT INTO material_fotografico
            (marca, formato, sensibilidad_iso, numero_exposiciones, estado, tipo_material)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                int idGenerado;

                String tipoMaterial;

                if (material instanceof PeliculaColor) {
                    tipoMaterial = "PeliculaColor";
                } else if (material instanceof PeliculaBlancoNegro) {
                    tipoMaterial = "PeliculaBlancoNegro";
                } else {
                    throw new SQLException("Tipo de material no válido.");
                }

                try (PreparedStatement statement = connection.prepareStatement(
                        sqlMaterial, Statement.RETURN_GENERATED_KEYS)) {

                    statement.setString(1, material.getMarca());
                    statement.setString(2, material.getFormato().name());
                    statement.setInt(3, material.getSensibilidadISO());
                    statement.setInt(4, material.getNumeroExposiciones());
                    statement.setString(5, material.getEstado());
                    statement.setString(6, tipoMaterial);

                    statement.executeUpdate();

                    try (ResultSet resultado = statement.getGeneratedKeys()) {

                        if (!resultado.next()) {
                            throw new SQLException("No se pudo obtener el ID generado.");
                        }

                        idGenerado = resultado.getInt(1);
                    }
                }

                material.setIdMaterial(idGenerado);

                if (material instanceof PeliculaColor pelicula) {

                    String sqlColor = """
                        INSERT INTO pelicula_color
                        (id_material, proceso_color, perfil_color)
                        VALUES (?, ?, ?)
                        """;

                    try (PreparedStatement statement = connection.prepareStatement(sqlColor)) {

                        statement.setInt(1, idGenerado);
                        statement.setString(2, pelicula.getProcesoColor());
                        statement.setString(3, pelicula.getPerfilColor());

                        statement.executeUpdate();
                    }

                } else if (material instanceof PeliculaBlancoNegro pelicula) {

                    String sqlBN = """
                        INSERT INTO pelicula_blanco_negro
                        (id_material, tipo_emulsion, revelador_recomendado)
                        VALUES (?, ?, ?)
                        """;

                    try (PreparedStatement statement = connection.prepareStatement(sqlBN)) {

                        statement.setInt(1, idGenerado);
                        statement.setString(2, pelicula.getTipoEmulsion());
                        statement.setString(3, pelicula.getReveladorRecomendado());

                        statement.executeUpdate();
                    }
                }

                connection.commit();

            } catch (SQLException | RuntimeException e) {

                connection.rollback();
                throw e;

            } finally {

                connection.setAutoCommit(true);
            }
        }
    }

    public void actualizar(MaterialFotografico material) throws SQLException {

        String sqlMaterial = """
            UPDATE material_fotografico
            SET marca = ?,
                formato = ?,
                sensibilidad_iso = ?,
                numero_exposiciones = ?,
                estado = ?
            WHERE id_material = ?
            """;

        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                // Actualizar datos generales
                try (PreparedStatement statement = connection.prepareStatement(sqlMaterial)) {

                    statement.setString(1, material.getMarca());
                    statement.setString(2, material.getFormato().name());
                    statement.setInt(3, material.getSensibilidadISO());
                    statement.setInt(4, material.getNumeroExposiciones());
                    statement.setString(5, material.getEstado());
                    statement.setInt(6, material.getIdMaterial());

                    int filas = statement.executeUpdate();

                    if (filas == 0) {
                        throw new SQLException("No existe un material con ese ID.");
                    }
                }

                // Actualizar datos específicos de película a color
                if (material instanceof PeliculaColor pelicula) {

                    String sqlColor = """
                        UPDATE pelicula_color
                        SET proceso_color = ?,
                            perfil_color = ?
                        WHERE id_material = ?
                        """;

                    try (PreparedStatement statement = connection.prepareStatement(sqlColor)) {

                        statement.setString(1, pelicula.getProcesoColor());
                        statement.setString(2, pelicula.getPerfilColor());
                        statement.setInt(3, material.getIdMaterial());

                        if (statement.executeUpdate() == 0) {
                            throw new SQLException("No se encontraron los datos de la película a color.");
                        }
                    }

                    // Actualizar datos específicos de película blanco y negro
                } else if (material instanceof PeliculaBlancoNegro pelicula) {

                    String sqlBN = """
                        UPDATE pelicula_blanco_negro
                        SET tipo_emulsion = ?,
                            revelador_recomendado = ?
                        WHERE id_material = ?
                        """;

                    try (PreparedStatement statement = connection.prepareStatement(sqlBN)) {

                        statement.setString(1, pelicula.getTipoEmulsion());
                        statement.setString(2, pelicula.getReveladorRecomendado());
                        statement.setInt(3, material.getIdMaterial());

                        if (statement.executeUpdate() == 0) {
                            throw new SQLException("No se encontraron los datos de la película blanco y negro.");
                        }
                    }

                } else {
                    throw new SQLException("Tipo de material no válido.");
                }

                connection.commit();

            } catch (SQLException | RuntimeException e) {

                connection.rollback();
                throw e;

            } finally {

                connection.setAutoCommit(true);
            }
        }
    }

    public void eliminar(int idMaterial) throws SQLException {

        String sql = """
            DELETE FROM material_fotografico
            WHERE id_material = ?
            """;

        try (Connection conexion = DatabaseConnection.getConnection();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, idMaterial);

            int filasAfectadas = statement.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se encontró el material fotográfico.");
            }
        }
    }

}
