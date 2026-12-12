
package cl.duoc.analoglab.model;

public abstract class MaterialFotografico {

    private int idMaterial;
    private String marca;
    private FormatoPelicula formato;
    private int sensibilidadISO;
    private int numeroExposiciones;
    private String estado;

    public MaterialFotografico(int idMaterial, String marca,
                               FormatoPelicula formato,
                               int sensibilidadISO,
                               int numeroExposiciones,
                               String estado) {

        this.idMaterial = idMaterial;
        this.marca = marca;
        this.formato = formato;
        this.sensibilidadISO = sensibilidadISO;
        this.numeroExposiciones = numeroExposiciones;
        this.estado = estado;
    }

    // Método abstracto
    public abstract String obtenerTipoRevelado();

    // Getters
    public int getIdMaterial() {
        return idMaterial;
    }

    public String getMarca() {
        return marca;
    }

    public FormatoPelicula getFormato() {
        return formato;
    }

    public int getSensibilidadISO() {
        return sensibilidadISO;
    }

    public int getNumeroExposiciones() {
        return numeroExposiciones;
    }

    public String getEstado() {
        return estado;
    }

    // Setters
    public void setIdMaterial(int idMaterial) {
        this.idMaterial = idMaterial;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setFormato(FormatoPelicula formato) {
        this.formato = formato;
    }

    public void setSensibilidadISO(int sensibilidadISO) {
        this.sensibilidadISO = sensibilidadISO;
    }

    public void setNumeroExposiciones(int numeroExposiciones) {
        this.numeroExposiciones = numeroExposiciones;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}

