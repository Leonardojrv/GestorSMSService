
package Libreria;

public class SmsService implements INotiService {

    @Override
    public void enviarNotificacion(String mensaje, String destinatario) {
        System.out.println("SMS Enviando SMS a " + destinatario + ": " + mensaje);
    }
    
}
