package cl.duoc.analoglab.repository;

import cl.duoc.analoglab.model.ServicioFotografico;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ServicioFotograficoRepository {

    private final ServicioFotograficoDAO servicioDAO;

    public ServicioFotograficoRepository() {
        this(new ServicioFotograficoDAOImpl());
    }

    public ServicioFotograficoRepository(ServicioFotograficoDAO servicioDAO) {
        this.servicioDAO = servicioDAO;
    }

    public List<ServicioFotografico> findAll() throws SQLException {
        return servicioDAO.findAll();
    }

    public Optional<ServicioFotografico> findById(int idServicio) throws SQLException {
        return servicioDAO.findById(idServicio);
    }

    public int save(ServicioFotografico servicio) throws SQLException {
        return servicioDAO.save(servicio);
    }

    public boolean update(ServicioFotografico servicio) throws SQLException {
        return servicioDAO.update(servicio);
    }

    public boolean delete(int idServicio) throws SQLException {
        return servicioDAO.delete(idServicio);
    }
}
