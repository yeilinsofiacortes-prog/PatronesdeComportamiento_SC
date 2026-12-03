
package com.mycompany.uniajc_logistic.model;

/**
 *
 * @author Usuario
 */
public class Producto {
    private String id;
    private String nombre;
    private double precio;
    private double pesoKg;
    private int stockDisponible;

    public Producto(String id, String nombre, double precio,
                    double pesoKg, int stockDisponible) {

        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.pesoKg = pesoKg;
        this.stockDisponible = stockDisponible;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }
}
