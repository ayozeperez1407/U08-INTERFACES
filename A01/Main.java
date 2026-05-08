public class Main {
    public static void main(String[] args) {
        // Instanciamos los objetos
        Bombilla bombillaSalon = new Bombilla();
        Televisor tvCuarto = new Televisor();

        // Pruebas con la Bombilla
        System.out.println("--- PRUEBA BOMBILLA ---");
        bombillaSalon.encender();
        bombillaSalon.conectar();
        bombillaSalon.mostrarInfoGeneral();
        bombillaSalon.apagar();

        System.out.println(); // Salto de línea

        // Pruebas con el Televisor
        System.out.println("--- PRUEBA TELEVISOR ---");
        tvCuarto.encender();
        tvCuarto.conectar(); // Aquí se verá el mensaje personalizado del firmware
        tvCuarto.mostrarInfoGeneral();
        tvCuarto.apagar();
    }
}