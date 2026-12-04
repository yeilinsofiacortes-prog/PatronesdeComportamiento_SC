
package com.mycompany.uniajc_logistic.state;

import com.mycompany.uniajc_logistic.model.Pedido;

public class Pendiente implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        pedido.cambiarEstado(new Pagado());
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new IllegalStateException(
                "No se puede preparar un pedido que aún no ha sido pagado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new IllegalStateException(
                "No se puede enviar un pedido que aún no ha sido pagado.");
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new IllegalStateException(
                "No se puede entregar un pedido pendiente.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.cambiarEstado(new Cancelado());
    }

    @Override
    public boolean permiteCambiarEnvio() {
        return true;
    }

    @Override
    public String obtenerNombre() {
        return "Pendiente";
    }
}
