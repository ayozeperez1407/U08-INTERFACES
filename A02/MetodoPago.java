interface MetodoPago {
    double IVA = 0.21;

    void procesarPago(double importe);
    
    default void logTransaccion(String info) {
        System.out.println("[LOG]: " + info);
    }

    default void generarFactura(double importe) {
        logTransaccion("Procesando factura...");
        double total = importe + (importe * IVA);
        System.out.println("Factura generada. Importe base: " + importe + "€. Total con IVA: " + total + "€");
    }
}

class PagoBizum implements MetodoPago {
    @Override
    public void procesarPago(double importe) {
        System.out.println("Pago por Bizum de " + importe + "€ aceptado.");
        generarFactura(importe);
    }
}

class PagoTarjeta implements MetodoPago {
    @Override
    public void procesarPago(double importe) {
        System.out.println("Pago con Tarjeta de " + importe + "€ autorizado por el banco.");
        generarFactura(importe);
    }
}