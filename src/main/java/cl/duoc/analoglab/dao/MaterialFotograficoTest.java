package cl.duoc.analoglab.dao;

import cl.duoc.analoglab.model.MaterialFotografico;
import cl.duoc.analoglab.model.PeliculaColor;
import cl.duoc.analoglab.model.FormatoPelicula;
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

        System.out.println("\n--- PRUEBA DE REGISTRO ---");

        try {

            PeliculaColor nuevaPelicula = new PeliculaColor(
                    0,
                    "Kodak Gold 200",
                    FormatoPelicula.MM35,
                    200,
                    36,
                    "Disponible",
                    "C-41",
                    "Cálido"
            );

            dao.guardar(nuevaPelicula);

            System.out.println("Película registrada correctamente.");
            System.out.println("ID generado: " + nuevaPelicula.getIdMaterial());

        } catch (SQLException e) {

            System.out.println("Error al registrar película:");
            e.printStackTrace();
        }

        System.out.println("\n--- PRUEBA DE ACTUALIZACIÓN ---");

        try {

            PeliculaColor pelicula = new PeliculaColor(
                    5,
                    "Kodak Gold 200",
                    FormatoPelicula.MM35,
                    200,
                    36,
                    "Disponible",
                    "C-41",
                    "Natural"
            );

            dao.actualizar(pelicula);

            System.out.println("Película actualizada correctamente.");

        } catch (SQLException e) {

            System.out.println("Error al actualizar película:");
            e.printStackTrace();
        }


        System.out.println("\n--- PRUEBA DE ELIMINACIÓN ---");

        try {

            dao.eliminar(5);

            System.out.println("Material eliminado correctamente.");

        } catch (SQLException e) {

            System.out.println("Error al eliminar material:");
            e.printStackTrace();
        }

    }




}
