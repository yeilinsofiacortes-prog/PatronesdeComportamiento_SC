package com.mycompany.uniajc_logistic.validation;

import com.mycompany.uniajc_logistic.model.Pedido;

public class ValidadorFraude extends ValidadorBase {

    private double limiteSospechoso;

    public ValidadorFraude(double limiteSospechoso) {
        this.limiteSospechoso = limiteSospechoso;
    }

    @Override
    public ResultadoValidacion validar(Pedido pedido) {

        if (pedido.calcularTotal() > limiteSospechoso
                && !pedido.getCliente().tieneHistorialCompras()) {

            return new ResultadoValidacion(
                    false,
                    "Pedido rechazado por posible fraude: "
                    + "el valor supera el límite permitido "
                    + "y el cliente no tiene historial de compras."
            );
        }

        return validarSiguiente(pedido);
    }
}
