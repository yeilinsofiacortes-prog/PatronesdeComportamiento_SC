package com.mycompany.uniajc_logistic.observer;

import com.mycompany.uniajc_logistic.model.Pedido;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AuditoriaLogger implements PedidoObserver {

    @Override
    public void actualizar(Pedido pedido, String estadoAnterior, String estadoNuevo) {

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        System.out.println("===== REGISTRO DE AUDITORIA =====");
        System.out.println("Fecha: " + LocalDateTime.now().format(formato));
        System.out.println("Estado anterior: " + estadoAnterior);
        System.out.println("Estado nuevo: " + estadoNuevo);
        System.out.println("Cambio registrado correctamente.");
    }
}