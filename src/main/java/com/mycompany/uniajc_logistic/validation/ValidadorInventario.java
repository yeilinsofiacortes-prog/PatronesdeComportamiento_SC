package com.mycompany.uniajc_logistic.validation;

import com.mycompany.uniajc_logistic.model.Pedido;
import com.mycompany.uniajc_logistic.model.DetallesPedido;

public class ValidadorInventario extends ValidadorBase {

    @Override
    public ResultadoValidacion validar(Pedido pedido) {

        for (DetallesPedido detalle : pedido.getDetalles()) {

            int cantidadSolicitada = detalle.getCantidad();

            int stockDisponible = detalle.getProducto()
                    .getStockDisponible();

            if (cantidadSolicitada > stockDisponible) {

                return new ResultadoValidacion(
                        false,
                        "Inventario insuficiente para el producto: "
                        + detalle.getProducto().getNombre()
                );
            }
        }

        return validarSiguiente(pedido);
    }
}
