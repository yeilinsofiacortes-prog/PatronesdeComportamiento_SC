package com.mycompany.uniajc_logistic.model;

/**
 *
 * @author Usuario
 */
public class DetallesPedido {
    private Producto producto;
    private int cantidad;

    public DetallesPedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public double calcularPesoTotal() {
        return producto.getPesoKg() * cantidad;
    }
}
