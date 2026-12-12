package cl.duoc.analoglab.model;

public class PeliculaColor extends MaterialFotografico implements Procesable {

    private String procesoColor;
    private String perfilColor;

    public PeliculaColor(int idMaterial, String marca,
                         FormatoPelicula formato,
                         int sensibilidadISO,
                         int numeroExposiciones,
                         String estado,
                         String procesoColor,
                         String perfilColor) {

        super(idMaterial, marca, formato, sensibilidadISO,
                numeroExposiciones, estado);

        this.procesoColor = procesoColor;
        this.perfilColor = perfilColor;
    }

    @Override
    public String obtenerTipoRevelado() {
        return procesoColor;
    }

    @Override
    public boolean esProcesable() {
        return "Disponible".equalsIgnoreCase(getEstado());
    }

    public String getProcesoColor() {
        return procesoColor;
    }

    public String getPerfilColor() {
        return perfilColor;
    }

    public void setProcesoColor(String procesoColor) {
        this.procesoColor = procesoColor;
    }

    public void setPerfilColor(String perfilColor) {
        this.perfilColor = perfilColor;
    }
}
