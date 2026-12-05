
package com.mycompany.uniajc_logistic.command;

import com.mycompany.uniajc_logistic.model.Pedido;

public class AplicrDescuento implements PedidoCommand {

    private final Pedido pedido;
    private final double nuevoDescuento;
    private double descuentoAnterior;
    private boolean ejecutado;

    public AplicrDescuento(Pedido pedido, double nuevoDescuento) {
        this.pedido = pedido;
        this.nuevoDescuento = nuevoDescuento;
        this.ejecutado = false;
    }

    @Override
    public void ejecutar() {
        descuentoAnterior = pedido.getDescuento();
        pedido.aplicarDescuento(nuevoDescuento);
        ejecutado = true;

        System.out.println("Descuento aplicado correctamente.");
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
                "No se puede deshacer el descuento porque el pedido ya fue enviado."
            );
        }

        pedido.aplicarDescuento(descuentoAnterior);
        ejecutado = false;

        System.out.println("Descuento deshecho correctamente.");
    }
}
