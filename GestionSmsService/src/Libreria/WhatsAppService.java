
package Libreria;

public class WhatsAppService implements INotiService {

    @Override
    public void enviarNotificacion(String mensaje, String destinatario) {
        System.out.println("WHATSAPP Enviando a " + destinatario + ": " + mensaje);
    }
    
}
