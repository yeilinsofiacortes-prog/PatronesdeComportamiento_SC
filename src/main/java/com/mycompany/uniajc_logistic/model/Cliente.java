package com.mycompany.uniajc_logistic.model;

/**
 *
 * @author Usuario
 */
public class Cliente {
    private String id;
    private String nombre;
    private boolean tieneHistorialCompras;

    public Cliente(String id, String nombre, boolean tieneHistorialCompras) {
        this.id = id;
        this.nombre = nombre;
        this.tieneHistorialCompras = tieneHistorialCompras;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean tieneHistorialCompras() {
        return tieneHistorialCompras;
    }
}
