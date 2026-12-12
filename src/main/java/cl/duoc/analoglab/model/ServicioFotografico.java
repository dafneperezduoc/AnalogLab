package cl.duoc.analoglab.model;

import java.math.BigDecimal;

public class ServicioFotografico {

    private int idServicio;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;

    public ServicioFotografico(int idServicio, String nombre,
                               String descripcion, BigDecimal precio) {

        this.idServicio = idServicio;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    // Getters
    public int getIdServicio() {
        return idServicio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    // Setters
    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
}
