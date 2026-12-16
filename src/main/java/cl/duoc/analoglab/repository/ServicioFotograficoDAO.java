package cl.duoc.analoglab.repository;

import cl.duoc.analoglab.model.ServicioFotografico;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ServicioFotograficoDAO {

    List<ServicioFotografico> findAll() throws SQLException;

    Optional<ServicioFotografico> findById(int idServicio) throws SQLException;

    int save(ServicioFotografico servicio) throws SQLException;

    boolean update(ServicioFotografico servicio) throws SQLException;

    boolean delete(int idServicio) throws SQLException;
}
