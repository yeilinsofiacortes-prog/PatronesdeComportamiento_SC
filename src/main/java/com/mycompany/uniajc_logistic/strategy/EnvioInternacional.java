
package com.mycompany.uniajc_logistic.strategy;

import java.util.Map;
import java.util.Objects;

public class EnvioInternacional implements EstrategiaEnvio{

    private Map<String, Double> tarifasPorZona;
    private double recargoArancelario;

    public EnvioInternacional(Map<String, Double> tarifasPorZona,
                              double recargoArancelario) {
        this.tarifasPorZona = Map.copyOf(tarifasPorZona);
        this.recargoArancelario = recargoArancelario;
    }

    @Override
    public double calcularCosto(double pesoTotal, String zonaGeografica) {

        double tarifaZona = Objects.requireNonNull(
                tarifasPorZona.get(zonaGeografica),
                "No existe una tarifa para la zona indicada"
        );

        return tarifaZona + recargoArancelario;
    }

    @Override
    public String obtenerNombre() {
        return "Envío Internacional";
    }
    
}
