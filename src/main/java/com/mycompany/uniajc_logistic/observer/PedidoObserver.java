package com.mycompany.uniajc_logistic.observer;

import com.mycompany.uniajc_logistic.model.Pedido;

public interface PedidoObserver {

    void actualizar(Pedido pedido, String estadoAnterior, String estadoNuevo);

}