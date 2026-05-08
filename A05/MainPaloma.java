// Reutilizamos la interfaz del ejercicio 3
interface Notificable {
    void enviarNotificacion(String mensaje);
}

public class MainPaloma {
    public static void main(String[] args) {
        
        // --- Uso de una CLASE ANÓNIMA ---
        // Creamos una implementación de Notificable "al vuelo" 
        // sin necesidad de crear una clase PalomaMensajera.java
        Notificable palomaMensajera = new Notificable() {
            @Override
            public void enviarNotificacion(String mensaje) {
                System.out.println(">>> EVENTO EXCLUSIVO <<<");
                System.out.println("Una paloma mensajera aterriza en tu ventana...");
                System.out.println("Mensaje entregado: " + mensaje);
                System.out.println("------------------------");
            }
        };

        // Enviamos el mensaje solicitado por el CEO
        palomaMensajera.enviarNotificacion("Cuu cuu: El CEO os saluda");
        
        // Nota: Esta clase anónima solo existe aquí, en este bloque de código.
        // Es la solución ideal para peticiones "raras" o de un solo uso.
    }
}