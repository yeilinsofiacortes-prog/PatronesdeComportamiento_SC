
package com.mycompany.uniajc_logistic.strategy;

public class EnvioEstandar implements EstrategiaEnvio{
    
    private double tarifaBase;
    private double costoPorKg;

    public EnvioEstandar(double tarifaBase, double costoPorKg) {
        this.tarifaBase = tarifaBase;
        this.costoPorKg = costoPorKg;
    }

    @Override
    public double calcularCosto(double pesoTotal, String zonaGeografica) {
        return tarifaBase + (pesoTotal * costoPorKg);
    }

    @Override
    public String obtenerNombre() {
        return "Envío Estándar";
    }
}

