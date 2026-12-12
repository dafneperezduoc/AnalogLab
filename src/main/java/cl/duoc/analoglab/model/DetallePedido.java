package cl.duoc.analoglab.model;

import java.math.BigDecimal;

public class DetallePedido {

    private int idDetalle;
    private int cantidad;
    private BigDecimal subtotal;
    private Pedido pedido;
    private ServicioFotografico servicio;

    public DetallePedido(int idDetalle, int cantidad,
                         BigDecimal subtotal, Pedido pedido,
                         ServicioFotografico servicio) {

        this.idDetalle = idDetalle;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.pedido = pedido;
        this.servicio = servicio;
    }

    // Getters
    public int getIdDetalle() {
        return idDetalle;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public ServicioFotografico getServicio() {
        return servicio;
    }

    // Setters
    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public void setServicio(ServicioFotografico servicio) {
        this.servicio = servicio;
    }
}
