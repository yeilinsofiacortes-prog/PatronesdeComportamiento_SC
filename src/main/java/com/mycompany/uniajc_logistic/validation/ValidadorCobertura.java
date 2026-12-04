package com.mycompany.uniajc_logistic.validation;

import com.mycompany.uniajc_logistic.model.Pedido;
import java.util.Set;

public class ValidadorCobertura extends ValidadorBase {

    private Set<String> zonasDisponibles;

    public ValidadorCobertura(Set<String> zonasDisponibles) {
        this.zonasDisponibles = Set.copyOf(zonasDisponibles);
    }

    @Override
    public ResultadoValidacion validar(Pedido pedido) {

        if (!zonasDisponibles.contains(pedido.getZonaGeografica())) {

            return new ResultadoValidacion(
                    false,
                    "No existe cobertura de entrega para la zona: "
                    + pedido.getZonaGeografica()
            );
        }

        return validarSiguiente(pedido);
    }
}