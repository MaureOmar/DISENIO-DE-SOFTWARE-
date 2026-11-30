public class Main_Ejercicio_06 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 06 | FACTORY METHOD | Factoría de Métodos de Pago para Comercio Electrónico ===");
        //Los datos de la orden determinan que creador especializado se utiliza.
        Creador_Pasarela_Pago_Ejercicio_06 creadorTarjeta = new Creador_Pasarela_Tarjeta_Credito_Ejercicio_06();
        Creador_Pasarela_Pago_Ejercicio_06 creadorTransferencia = new Creador_Pasarela_Transferencia_Bancaria_Ejercicio_06();
        Creador_Pasarela_Pago_Ejercicio_06 creadorMonedero = new Creador_Pasarela_Monedero_Digital_Ejercicio_06();

        Pasarela_Pago_Ejercicio_06 pasarelaTarjeta = creadorTarjeta.crearPasarelaPara("ORD-100", 1000);
        Pasarela_Pago_Ejercicio_06 pasarelaTransferencia = creadorTransferencia.crearPasarelaPara("ORD-200", 800);
        Pasarela_Pago_Ejercicio_06 pasarelaMonedero = creadorMonedero.crearPasarelaPara("ORD-300", 50);

        Comprobante_Pago_Ejercicio_06 comprobanteTarjeta = pasarelaTarjeta.cobrar("ORD-100", 1000);
        Comprobante_Pago_Ejercicio_06 comprobanteTransferencia = pasarelaTransferencia.cobrar("ORD-200", 800);
        Comprobante_Pago_Ejercicio_06 comprobanteMonedero = pasarelaMonedero.cobrar("ORD-300", 50);

        System.out.println("Comprobante: " + comprobanteTarjeta.getPasarela()
                + " | total: $" + comprobanteTarjeta.getTotal());
        System.out.println("Comprobante: " + comprobanteTransferencia.getPasarela()
                + " | total: $" + comprobanteTransferencia.getTotal());
        System.out.println("Comprobante: " + comprobanteMonedero.getPasarela()
                + " | total: $" + comprobanteMonedero.getTotal());

        try {
            creadorTransferencia.crearPasarelaPara("ORD-300", 100);
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Transferencia rechazada: " + excepcion.getMessage());
        }
    }
}
