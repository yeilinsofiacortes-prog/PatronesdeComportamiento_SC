
package com.mycompany.uniajc_logistic.validation;

import com.mycompany.uniajc_logistic.model.Pedido;
import java.util.Set;

public class CadenaValidacion {

    private final ValidadorPedido primerValidador;

    public CadenaValidacion(double limiteSospechoso,
                            Set<String> zonasDisponibles) {

        // Crear los validadores
        ValidadorInventario inventario = new ValidadorInventario();

        ValidadorFraude fraude =
                new ValidadorFraude(limiteSospechoso);

        ValidadorCobertura cobertura =
                new ValidadorCobertura(zonasDisponibles);

        // Conectar los validadores en orden
        inventario.establecerSiguiente(fraude);
        fraude.establecerSiguiente(cobertura);

        // Definir el primer validador
        this.primerValidador = inventario;
    }

    public ResultadoValidacion validar(Pedido pedido) {
        return primerValidador.validar(pedido);
    }
}

