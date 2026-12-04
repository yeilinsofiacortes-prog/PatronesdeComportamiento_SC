
package com.mycompany.uniajc_logistic.state;

import com.mycompany.uniajc_logistic.model.Pedido;

public class Entregado implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya fue entregado.");
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya fue entregado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya fue entregado.");
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya fue entregado.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new IllegalStateException("No se puede cancelar un pedido entregado.");
    }

    @Override
    public boolean permiteCambiarEnvio() {
        return false;
    }

    @Override
    public String obtenerNombre() {
        return "Entregado";
    }
}
