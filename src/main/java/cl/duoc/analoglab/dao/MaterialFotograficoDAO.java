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
import java.util.ArrayList;
import java.util.List;

public class MaterialFotograficoDAO {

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
}
