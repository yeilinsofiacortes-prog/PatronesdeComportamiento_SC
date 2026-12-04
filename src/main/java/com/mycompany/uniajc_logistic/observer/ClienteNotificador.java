package com.mycompany.uniajc_logistic.observer;

import com.mycompany.uniajc_logistic.model.Pedido;

public class ClienteNotificador implements PedidoObserver {

    @Override
    public void actualizar(Pedido pedido, String estadoAnterior, String estadoNuevo) {

        System.out.println("===== NOTIFICACION AL CLIENTE =====");
        System.out.println("Su pedido ha cambiado de estado.");
        System.out.println("Estado anterior: " + estadoAnterior);
        System.out.println("Estado nuevo: " + estadoNuevo);
        System.out.println("Notificacion enviada correctamente.");
    }
}