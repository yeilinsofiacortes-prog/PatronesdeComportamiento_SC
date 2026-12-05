
import observer.PedidoObservable;
import observer.ClienteNotificador;
import observer.BodegaListener;
import observer.AuditoriaLogger;

public class PruebaObserver {

    public static void main(String[] args) {

        PedidoObservable pedido = new PedidoObservable();

        // Registrar los tres observadores
        pedido.agregarObservador(new ClienteNotificador());
        pedido.agregarObservador(new BodegaListener());
        pedido.agregarObservador(new AuditoriaLogger());

        System.out.println("ESTADO INICIAL: " + pedido.getEstado());

        // Cambiar el estado del pedido
        System.out.println("\nCAMBIANDO PEDIDO A PAGADO...\n");
        pedido.cambiarEstado("Pagado");

        System.out.println("\nCAMBIANDO PEDIDO A EN PREPARACION...\n");
        pedido.cambiarEstado("EnPreparacion");

    }
}
