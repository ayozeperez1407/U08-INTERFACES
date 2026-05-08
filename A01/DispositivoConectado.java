public interface DispositivoConectado {
    // Constante (valor inmutable)
    String TIPO_RED = "Wi-Fi 7";

    // Métodos abstractos (obligatorios para las clases)
    void encender();
    void apagar();

    // Método con implementación por defecto
    default void conectar() {
        System.out.println("Conectando dispositivo a la red: " + TIPO_RED);
    }

    // Mensaje común para todos los dispositivos
    default void mostrarInfoGeneral() {
        System.out.println("Información: Este dispositivo utiliza tecnología de bajo consumo.");
    }
}