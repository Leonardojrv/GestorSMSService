
package app;
import Libreria.*;
import java.util.Scanner;

public class appEntregas {
    static Scanner sc = new Scanner(System.in);
    
    public static String input(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }
    
    public static void main(String[] args){
        String Npedido="1";
        String productos="audifonos sony, mouse redmagic";
        String FechaLlegada="29/02/2110";

        Pedido pedi = new Pedido();
        
        pedi.setNpedido(Npedido);
        pedi.setProductos(productos);
        pedi.setFechaLlegada(FechaLlegada);
        
        MostrarDatos.MostrarDatos(pedi);
        
        System.out.println("Por donde quiere que se le avise cuando llegue su pedido?");
        System.out.println("1. WhatsApp");
        System.out.println("2. Email");
        System.out.println("3. SMS");
        String opcion = input("Seleccione una opcion (1-3): ");
        
        INotiService canalElegido = null;
        
        switch (opcion) {
            case "1":
                canalElegido = new WhatsAppService();
                break;
            case "2":
                canalElegido = new EmailService();
                break;
            case "3":
                canalElegido = new SmsService();
                break;
            default:
                System.out.println("️Opcion no valida. Se usara Email por defecto.");
                canalElegido = new EmailService();
                break;
        }
        
        System.out.println("\n[Procesando envio...]");
        
        OrderService service = new OrderService(canalElegido);
        
        service.completarPedido(pedi.getNpedido(), "Contacto_Del_Usuario");
    
    }
}
