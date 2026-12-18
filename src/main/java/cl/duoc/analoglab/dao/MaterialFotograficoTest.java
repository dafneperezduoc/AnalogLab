package cl.duoc.analoglab.dao;

import cl.duoc.analoglab.model.MaterialFotografico;

import java.sql.SQLException;
import java.util.List;

public class MaterialFotograficoTest {

    public static void main(String[] args) {

        MaterialFotograficoDAO dao = new MaterialFotograficoDAO();

        try {

            List<MaterialFotografico> materiales = dao.listarTodos();

            System.out.println("Materiales encontrados: " + materiales.size());
            System.out.println("--------------------------------");

            for (MaterialFotografico material : materiales) {

                System.out.println("ID: " + material.getIdMaterial());
                System.out.println("Marca: " + material.getMarca());
                System.out.println("Formato: " + material.getFormato());
                System.out.println("ISO: " + material.getSensibilidadISO());
                System.out.println("Exposiciones: " + material.getNumeroExposiciones());
                System.out.println("Estado: " + material.getEstado());
                System.out.println("Revelado: " + material.obtenerTipoRevelado());

                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {

            System.out.println("Error al consultar materiales:");
            e.printStackTrace();
        }
    }
}
