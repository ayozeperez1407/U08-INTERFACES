interface Notificable {
    void enviarNotificacion(String mensaje);
}

class NotificacionEmail implements Notificable {
    public void enviarNotificacion(String msg) { System.out.println("ENVIANDO EMAIL: " + msg); }
}

class NotificacionSMS implements Notificable {
    public void enviarNotificacion(String msg) { System.out.println("ENVIANDO SMS: " + msg); }
}

class NotificacionPush implements Notificable {
    public void enviarNotificacion(String msg) { System.out.println("NOTIFICACIÓN PUSH APP: " + msg); }
}

// Main Emergencia
public class MainNotificaciones {
    public static void main(String[] args) {
        List<Notificable> canales = Arrays.asList(new NotificacionEmail(), new NotificacionSMS(), new NotificacionPush());
        
        String emergencia = "Mantenimiento urgente del servidor";
        for (Notificable canal : canales) {
            canal.enviarNotificacion(emergencia);
        }
    }
}