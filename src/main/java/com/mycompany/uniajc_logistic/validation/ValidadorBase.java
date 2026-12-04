package com.mycompany.uniajc_logistic.validation;

import com.mycompany.uniajc_logistic.model.Pedido;

public abstract class ValidadorBase implements ValidadorPedido {

    private ValidadorPedido siguiente;

    @Override
    public void establecerSiguiente(ValidadorPedido siguiente) {
        this.siguiente = siguiente;
    }

    protected ResultadoValidacion validarSiguiente(Pedido pedido) {

        if (siguiente != null) {
            return siguiente.validar(pedido);
        }

        return new ResultadoValidacion(
                true,
                "El pedido superó todas las validaciones."
        );
    }
}