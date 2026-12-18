package cl.duoc.analoglab.repository;

import cl.duoc.analoglab.dao.MaterialFotograficoDAOInterface;
import cl.duoc.analoglab.model.MaterialFotografico;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.SQLException;

public class MaterialFotograficoRepository {

    private final MaterialFotograficoDAOInterface dao;

    private final ObservableList<MaterialFotografico> materiales =
            FXCollections.observableArrayList();

    public MaterialFotograficoRepository(
            MaterialFotograficoDAOInterface dao) {
        this.dao = dao;
    }

    public ObservableList<MaterialFotografico> obtenerMateriales() {
        return materiales;
    }

    public void cargarTodos() throws SQLException {
        materiales.setAll(dao.listarTodos());
    }

    public void guardar(MaterialFotografico material) throws SQLException {
        dao.guardar(material);
        cargarTodos();
    }

    public void actualizar(MaterialFotografico material) throws SQLException {
        dao.actualizar(material);
        cargarTodos();
    }

    public void eliminar(int idMaterial) throws SQLException {
        dao.eliminar(idMaterial);
        cargarTodos();
    }
}
