
package com.mycompany.uniajc_logistic.command;

import com.mycompany.uniajc_logistic.model.Pedido;

public class CambiarDireccion implements PedidoCommand {

    private final Pedido pedido;
    private final String nuevaDireccion;
    private String direccionAnterior;
    private boolean ejecutado;

    public CambiarDireccion(Pedido pedido, String nuevaDireccion) {
        this.pedido = pedido;
        this.nuevaDireccion = nuevaDireccion;
        this.ejecutado = false;
    }

    @Override
    public void ejecutar() {
        direccionAnterior = pedido.getDireccionEntrega();
        pedido.cambiarDireccionEntrega(nuevaDireccion);
        ejecutado = true;

        System.out.println("Direccion actualizada correctamente.");
    }

    @Override
    public void undo() {
        if (!ejecutado) {
            throw new IllegalStateException(
                "No se puede deshacer un comando no ejecutado."
            );
        }

        if ("Enviado".equalsIgnoreCase(pedido.getNombreEstado())) {
            throw new IllegalStateException(
                "No se puede cambiar la direccion porque el pedido ya fue enviado."
            );
        }

        pedido.cambiarDireccionEntrega(direccionAnterior);
        ejecutado = false;

        System.out.println("Cambio de direccion deshecho correctamente.");
    }
}
