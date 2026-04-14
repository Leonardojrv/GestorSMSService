
package Libreria;

public class MostrarDatos {
    public static void MostrarDatos(Pedido pedi){
            System.out.println("____Datos del pedido____");
            System.out.println("Numero de pedido: " + pedi.getNpedido());
            System.out.println("lista de productos: " + pedi.getProductos());
            System.out.println("fecha de llegada: " + pedi.getFechaLlegada());
            System.out.println("");
        }
}
