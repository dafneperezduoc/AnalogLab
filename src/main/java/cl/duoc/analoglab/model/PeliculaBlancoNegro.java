package cl.duoc.analoglab.model;

public class PeliculaBlancoNegro extends MaterialFotografico implements Procesable {

    private String tipoEmulsion;
    private String reveladorRecomendado;

    public PeliculaBlancoNegro(int idMaterial, String marca,
                               FormatoPelicula formato,
                               int sensibilidadISO,
                               int numeroExposiciones,
                               String estado,
                               String tipoEmulsion,
                               String reveladorRecomendado) {

        super(idMaterial, marca, formato, sensibilidadISO,
                numeroExposiciones, estado);

        this.tipoEmulsion = tipoEmulsion;
        this.reveladorRecomendado = reveladorRecomendado;
    }

    @Override
    public String obtenerTipoRevelado() {
        return reveladorRecomendado;
    }

    @Override
    public boolean esProcesable() {
        return "Disponible".equalsIgnoreCase(getEstado());
    }

    public String getTipoEmulsion() {
        return tipoEmulsion;
    }

    public String getReveladorRecomendado() {
        return reveladorRecomendado;
    }

    public void setTipoEmulsion(String tipoEmulsion) {
        this.tipoEmulsion = tipoEmulsion;
    }

    public void setReveladorRecomendado(String reveladorRecomendado) {
        this.reveladorRecomendado = reveladorRecomendado;
    }
}

