public class MainOficina {
    public static void main(String[] args) {
        // Instancia de ambos objetos
        ImpresoraBasica basica = new ImpresoraBasica();
        ImpresoraAvanzada avanzada = new ImpresoraAvanzada();

        System.out.println("--- Probando Impresora Básica ---");
        basica.imprimir();
        
        // COMENTARIO DE COMPROBACIÓN:
        // Si intentamos hacer basica.escanear(); el compilador da error porque
        // la clase ImpresoraBasica solo implementa Imprimible, no tiene el método escanear.
        // basica.escanear(); // <--- ERROR DE COMPILACIÓN

        System.out.println("\n--- Probando Impresora Avanzada ---");
        avanzada.imprimir();
        avanzada.escanear(); // Funciona porque implementa Multifuncion (Imprimible + Escaneable)
    }
}