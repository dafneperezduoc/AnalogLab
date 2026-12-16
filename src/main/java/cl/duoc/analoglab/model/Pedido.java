package cl.duoc.analoglab.model;

import java.time.LocalDate;

public class Pedido {

    private int idPedido;
    private int idCliente;
    private LocalDate fechaRecepcion;
    private LocalDate fechaEntrega;
    private EstadoPedido estado;
    private String observaciones;

    public Pedido() {
    }

    public Pedido(
            int idCliente,
            LocalDate fechaRecepcion,
            LocalDate fechaEntrega,
            EstadoPedido estado,
            String observaciones) {
        this.idCliente = idCliente;
        this.fechaRecepcion = fechaRecepcion;
        this.fechaEntrega = fechaEntrega;
        this.estado = estado;
        this.observaciones = observaciones;
    }

    public Pedido(
            int idPedido,
            int idCliente,
            LocalDate fechaRecepcion,
            LocalDate fechaEntrega,
            EstadoPedido estado,
            String observaciones) {
        this.idPedido = idPedido;
        this.idCliente = idCliente;
        this.fechaRecepcion = fechaRecepcion;
        this.fechaEntrega = fechaEntrega;
        this.estado = estado;
        this.observaciones = observaciones;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public LocalDate getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(LocalDate fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
