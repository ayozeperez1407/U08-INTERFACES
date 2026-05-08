public class Bombilla implements DispositivoConectado {
    @Override
    public void encender() {
        System.out.println("La bombilla se ilumina con intensidad gradual.");
    }

    @Override
    public void apagar() {
        System.out.println("La bombilla se ha apagado por completo.");
    }
}