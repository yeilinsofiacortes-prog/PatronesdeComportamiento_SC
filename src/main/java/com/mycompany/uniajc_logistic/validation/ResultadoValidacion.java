package com.mycompany.uniajc_logistic.validation;

public class ResultadoValidacion {

    private boolean aprobado;
    private String motivo;

    public ResultadoValidacion(boolean aprobado, String motivo) {
        this.aprobado = aprobado;
        this.motivo = motivo;
    }

    public boolean isAprobado() {
        return aprobado;
    }

    public String getMotivo() {
        return motivo;
    }
}