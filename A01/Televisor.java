public class Televisor implements DispositivoConectado {
    @Override
    public void encender() {
        System.out.println("El televisor muestra el logo de inicio y activa los altavoces.");
    }

    @Override
    public void apagar() {
        System.out.println("El televisor se apaga y entra en modo de espera.");
    }

    @Override
    public void conectar() {
        // Ejecutamos el mensaje estándar y añadimos el del firmware
        System.out.println("Conectando a " + TIPO_RED + " y buscando actualizaciones de firmware...");
    }
}