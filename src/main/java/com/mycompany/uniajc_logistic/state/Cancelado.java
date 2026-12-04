
package com.mycompany.uniajc_logistic.state;

import com.mycompany.uniajc_logistic.model.Pedido;

public class Cancelado implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        throw new IllegalStateException("No se puede pagar un pedido cancelado.");
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new IllegalStateException("No se puede preparar un pedido cancelado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new IllegalStateException("No se puede enviar un pedido cancelado.");
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new IllegalStateException("No se puede entregar un pedido cancelado.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya está cancelado.");
    }

    @Override
    public boolean permiteCambiarEnvio() {
        return false;
    }

    @Override
    public String obtenerNombre() {
        return "Cancelado";
    }
}
