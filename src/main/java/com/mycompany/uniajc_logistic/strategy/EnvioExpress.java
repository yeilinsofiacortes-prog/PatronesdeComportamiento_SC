
package com.mycompany.uniajc_logistic.strategy;

public class EnvioExpress implements EstrategiaEnvio{
     private double tarifaBase;
    private double costoPrioridad;

    public EnvioExpress(double tarifaBase, double costoPrioridad) {
        this.tarifaBase = tarifaBase;
        this.costoPrioridad = costoPrioridad;
    }

    @Override
    public double calcularCosto(double pesoTotal, String zonaGeografica) {
        return (tarifaBase * 1.8) + costoPrioridad;
    }

    @Override
    public String obtenerNombre() {
        return "Envío Express";
    }
}
