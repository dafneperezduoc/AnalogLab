package cl.duoc.analoglab.dao;

import cl.duoc.analoglab.model.MaterialFotografico;

import java.sql.SQLException;
import java.util.List;

public interface MaterialFotograficoDAOInterface {

    List<MaterialFotografico> listarTodos() throws SQLException;

    void guardar(MaterialFotografico material) throws SQLException;

    void actualizar(MaterialFotografico material) throws SQLException;

    void eliminar(int idMaterial) throws SQLException;
}
