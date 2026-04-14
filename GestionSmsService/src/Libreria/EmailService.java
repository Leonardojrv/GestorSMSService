
package Libreria;

public class EmailService implements INotiService {

    @Override
    public void enviarNotificacion(String mensaje, String destinatario) {
        System.out.println("EMAIL Enviando correo a " + destinatario + ": " + mensaje);
    }
    
}
