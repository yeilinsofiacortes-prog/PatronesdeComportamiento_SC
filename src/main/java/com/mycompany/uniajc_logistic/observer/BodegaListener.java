package com.mycompany.uniajc_logistic.observer;

import com.mycompany.uniajc_logistic.model.Pedido;

public class BodegaListener implements PedidoObserver {

    @Override
    public void actualizar(Pedido pedido, String estadoAnterior, String estadoNuevo) {

        if ("Pagado".equalsIgnoreCase(estadoNuevo)) {

            System.out.println("===== SISTEMA DE BODEGA =====");
            System.out.println("El pedido ha sido pagado.");
            System.out.println("Generando orden de alistamiento...");
            System.out.println("Orden de alistamiento generada correctamente.");

        }
    }
}