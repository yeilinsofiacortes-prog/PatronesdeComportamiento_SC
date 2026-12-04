
package com.mycompany.uniajc_logistic.state;

import com.mycompany.uniajc_logistic.model.Pedido;

public class Pagado implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya está pagado.");
    }

    @Override
    public void preparar(Pedido pedido) {
        pedido.cambiarEstado(new EnPreparacion());
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new IllegalStateException("El pedido debe estar en preparación antes de enviarse.");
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
        return "Pagado";
    }
}
