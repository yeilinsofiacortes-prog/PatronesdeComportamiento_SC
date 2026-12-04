
package com.mycompany.uniajc_logistic.strategy;

public interface EstrategiaEnvio {
    double calcularCosto(double pesoTotal, String zonaGeografica);

    String obtenerNombre();
}

