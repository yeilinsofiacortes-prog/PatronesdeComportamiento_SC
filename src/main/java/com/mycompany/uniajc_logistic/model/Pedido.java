
package com.mycompany.uniajc_logistic.model;

import com.mycompany.uniajc_logistic.strategy.EstrategiaEnvio;
import com.mycompany.uniajc_logistic.state.EstadoPedido;
import com.mycompany.uniajc_logistic.observer.PedidoObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Pedido {

    private String id;
    private Cliente cliente;
    private List<DetallesPedido> detalles;
    private String direccionEntrega;
    private String zonaGeografica;

    private EstrategiaEnvio estrategiaEnvio;
    private EstadoPedido estado;

    private double descuento;

    private final List<PedidoObserver> observadores;

    public Pedido(String id, Cliente cliente,
                  List<DetallesPedido> detalles,
                  String direccionEntrega,
                  String zonaGeografica,
                  EstrategiaEnvio estrategiaEnvio,
                  EstadoPedido estadoInicial) {

        this.id = Objects.requireNonNull(id);
        this.cliente = Objects.requireNonNull(cliente);
        this.detalles = new ArrayList<>(detalles);
        this.direccionEntrega = Objects.requireNonNull(direccionEntrega);
        this.zonaGeografica = Objects.requireNonNull(zonaGeografica);
        this.estrategiaEnvio = Objects.requireNonNull(estrategiaEnvio);
        this.estado = Objects.requireNonNull(estadoInicial);

        this.descuento = 0;
        this.observadores = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<DetallesPedido> getDetalles() {
        return List.copyOf(detalles);
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public String getZonaGeografica() {
        return zonaGeografica;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public String getNombreEstado() {
    return estado.obtenerNombre();
}

// Métodos que delegan las operaciones al estado actual

public void pagar() {
    estado.pagar(this);
}

public void preparar() {
    estado.preparar(this);
}

public void enviar() {
    estado.enviar(this);
}

public void entregar() {
    estado.entregar(this);
}

public void cancelar() {
    estado.cancelar(this);
}

    public EstrategiaEnvio getEstrategiaEnvio() {
        return estrategiaEnvio;
    }

    public double getDescuento() {
        return descuento;
    }

    public double calcularSubtotal() {
        return detalles.stream()
                .mapToDouble(DetallesPedido::calcularSubtotal)
                .sum();
    }

    public double calcularPesoTotal() {
        return detalles.stream()
                .mapToDouble(DetallesPedido::calcularPesoTotal)
                .sum();
    }

    public double calcularCostoEnvio() {
        return estrategiaEnvio.calcularCosto(
                calcularPesoTotal(),
                zonaGeografica
        );
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularCostoEnvio() - descuento;
    }

    public void cambiarEstrategiaEnvio(EstrategiaEnvio nuevaEstrategia) {

        if (!estado.permiteCambiarEnvio()) {
            throw new IllegalStateException(
                    "No se puede cambiar el envío después del pago"
            );
        }

        this.estrategiaEnvio = Objects.requireNonNull(nuevaEstrategia);
    }

    public void cambiarEstado(EstadoPedido nuevoEstado) {

        EstadoPedido estadoAnterior = this.estado;

        this.estado = Objects.requireNonNull(nuevoEstado);

        notificarObservadores(
                estadoAnterior.obtenerNombre(),
                nuevoEstado.obtenerNombre()
        );
    }

    public void agregarObservador(PedidoObserver observador) {
        observadores.add(Objects.requireNonNull(observador));
    }

    public void eliminarObservador(PedidoObserver observador) {
        observadores.remove(observador);
    }

    private void notificarObservadores(
            String estadoAnterior, String estadoNuevo) {

        for (PedidoObserver observador : observadores) {
            observador.actualizar(
                    this, estadoAnterior, estadoNuevo
            );
        }
    }

    public void cambiarDireccionEntrega(String nuevaDireccion) {
        this.direccionEntrega = Objects.requireNonNull(nuevaDireccion);
    }

    public void aplicarDescuento(double nuevoDescuento) {

        if (nuevoDescuento < 0
                || nuevoDescuento > calcularSubtotal() + calcularCostoEnvio()) {
            throw new IllegalArgumentException(
                    "El descuento no es válido"
            );
        }

        this.descuento = nuevoDescuento;
    }
}
