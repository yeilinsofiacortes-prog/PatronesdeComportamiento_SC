
package com.mycompany.uniajc_logistic.validation;

import com.mycompany.uniajc_logistic.model.Cliente;
import com.mycompany.uniajc_logistic.model.DetallesPedido;
import com.mycompany.uniajc_logistic.model.Pedido;
import com.mycompany.uniajc_logistic.model.Producto;
import com.mycompany.uniajc_logistic.state.Pendiente;
import com.mycompany.uniajc_logistic.strategy.EnvioEstandar;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CadenaValidacionTest {

    private Pedido crearPedido(
            int stock,
            double precio,
            boolean tieneHistorial,
            String zona) {

        Cliente cliente = new Cliente(
                "C001", "Cliente de prueba", tieneHistorial
        );

        Producto producto = new Producto(
                "P001", "Producto de prueba",
                precio, 1.0, stock
        );

        DetallesPedido detalle = new DetallesPedido(
                producto, 2
        );

        return new Pedido(
                "PED001",
                cliente,
                List.of(detalle),
                "Calle 10",
                zona,
                new EnvioEstandar(100, 10),
                new Pendiente()
        );
    }

    private CadenaValidacion crearCadena(double limite) {
        return new CadenaValidacion(
                limite,
                Set.of("CENTRO", "NORTE", "SUR")
        );
    }

    @Test
    public void pedidoAprobadoPorTodosLosValidadores() {

        Pedido pedido = crearPedido(
                10, 100, true, "CENTRO"
        );

        ResultadoValidacion resultado =
                crearCadena(10000).validar(pedido);

        assertTrue(resultado.isAprobado());
    }

    @Test
    public void pedidoRechazadoPorFaltaDeInventario() {

        Pedido pedido = crearPedido(
                1, 100, true, "CENTRO"
        );

        ResultadoValidacion resultado =
                crearCadena(10000).validar(pedido);

        assertFalse(resultado.isAprobado());
        assertTrue(resultado.getMotivo().contains(
                "Inventario insuficiente"
        ));
    }

    @Test
    public void pedidoRechazadoPorPosibleFraude() {

        Pedido pedido = crearPedido(
                10, 1000, false, "CENTRO"
        );

        ResultadoValidacion resultado =
                crearCadena(1000).validar(pedido);

        assertFalse(resultado.isAprobado());
        assertTrue(resultado.getMotivo().contains(
                "posible fraude"
        ));
    }

    @Test
    public void pedidoRechazadoPorFaltaDeCobertura() {

        Pedido pedido = crearPedido(
                10, 100, true, "OCCIDENTE"
        );

        ResultadoValidacion resultado =
                crearCadena(10000).validar(pedido);

        assertFalse(resultado.isAprobado());
        assertTrue(resultado.getMotivo().contains(
                "No existe cobertura"
        ));
    }
}
