
package Libreria;

public class OrderService {
    private final INotiService notificador;

    public OrderService(INotiService notificador) {
        this.notificador = notificador;
    }

    public void completarPedido(String pedidoId, String clienteContacto) {
        
        System.out.println("Pedido " + pedidoId + " completado con exito.");
        
        notificador.enviarNotificacion("Tu pedido esta en camino", clienteContacto);
    }
}
