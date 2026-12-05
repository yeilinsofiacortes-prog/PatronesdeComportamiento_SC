package com.mycompany.uniajc_logistic.command;

public class InvocadorCommand{

    private PedidoCommand comando;

    public void ejecutarComando(PedidoCommand comando) {
        this.comando = comando;
        this.comando.ejecutar();
    }

    public void deshacerComando() {
        if (comando == null) {
            throw new IllegalStateException(
                    "No hay ningun comando para deshacer."
            );
        }

        comando.undo();
        comando = null;
    }
}