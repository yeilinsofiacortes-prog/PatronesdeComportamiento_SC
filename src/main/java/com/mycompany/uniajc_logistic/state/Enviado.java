
package com.mycompany.uniajc_logistic.state;
import com.mycompany.uniajc_logistic.model.Pedido;
import com.mycompany.uniajc_logistic.model.TransicionEstadoInvalidaException;

public class Enviado implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya fue pagado.");
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya fue enviado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya fue enviado.");
    }

    @Override
    public void entregar(Pedido pedido) {
        pedido.cambiarEstado(new Entregado());
    }

    @Override
    public void cancelar(Pedido pedido) {
       throw new TransicionEstadoInvalidaException( 
               "No se puede cancelar un pedido que ya fue enviado.");
    }

    @Override
    public boolean permiteCambiarEnvio() {
        return false;
    }

    @Override
    public String obtenerNombre() {
        return "Enviado";
    }
}
