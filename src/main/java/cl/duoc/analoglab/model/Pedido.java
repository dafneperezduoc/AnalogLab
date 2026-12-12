package cl.duoc.analoglab.model;

import java.time.LocalDate;

public class Pedido {

    private int idPedido;
    private LocalDate fechaRecepcion;
    private LocalDate fechaEntrega;
    private String estado;
    private String observaciones;
    private Cliente cliente;
    private MaterialFotografico material;

    public Pedido(int idPedido, LocalDate fechaRecepcion,
                  LocalDate fechaEntrega, String estado,
                  String observaciones, Cliente cliente,
                  MaterialFotografico material) {

        this.idPedido = idPedido;
        this.fechaRecepcion = fechaRecepcion;
        this.fechaEntrega = fechaEntrega;
        this.estado = estado;
        this.observaciones = observaciones;
        this.cliente = cliente;
        this.material = material;
    }

    // Getters
    public int getIdPedido() {
        return idPedido;
    }

    public LocalDate getFechaRecepcion() {
        return fechaRecepcion;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public String getEstado() {
        return estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public MaterialFotografico getMaterial() {
        return material;
    }

    // Setters
    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public void setFechaRecepcion(LocalDate fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setMaterial(MaterialFotografico material) {
        this.material = material;
    }
}
