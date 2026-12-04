
package com.mycompany.uniajc_logistic.validation;
import com.mycompany.uniajc_logistic.model.Pedido;

public interface ValidadorPedido {
    ResultadoValidacion validar(Pedido pedido);

    void establecerSiguiente(ValidadorPedido siguiente);
}
