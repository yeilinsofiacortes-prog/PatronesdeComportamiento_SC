
package com.mycompany.uniajc_logistic.state;


import com.mycompany.uniajc_logistic.model.Pedido;

public interface EstadoPedido {
    
    void pagar(Pedido pedido);

    void preparar(Pedido pedido);

    void enviar(Pedido pedido);

    void entregar(Pedido pedido);

    void cancelar(Pedido pedido);

    boolean permiteCambiarEnvio();
    
    String obtenerNombre();

}
