
package com.mycompany.uniajc_logistic.state;

import com.mycompany.uniajc_logistic.model.Pedido;

public class EnPreparacion implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya está pagado.");
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya está en preparación.");
    }

    @Override
    public void enviar(Pedido pedido) {
        pedido.cambiarEstado(new Enviado());
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new IllegalStateException("El pedido debe enviarse antes de entregarse.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.cambiarEstado(new Cancelado());
    }

    @Override
    public boolean permiteCambiarEnvio() {
        return false;
    }

    @Override
    public String obtenerNombre() {
        return "En preparación";
    }
}
