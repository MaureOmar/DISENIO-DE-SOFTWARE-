public class Main_Ejercicio_16 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 16 | FACTORY METHOD | Factoría de Métodos de Envío Logístico ===");
        Destino_Envio_Ejercicio_16 destino = new Destino_Envio_Ejercicio_16(
                4.5, 320, "Mendoza", "Ciudad de Mendoza", "5500", "Sucursal Centro");

        //La factoria valida el destino antes de construir el metodo de envio.
        Creador_Metodo_Envio_Ejercicio_16 creadorCorreo = new Creador_Envio_Correo_Postal_Ejercicio_16();
        Creador_Metodo_Envio_Ejercicio_16 creadorExpreso = new Creador_Envio_Expreso_Privado_Ejercicio_16();
        Creador_Metodo_Envio_Ejercicio_16 creadorRetiro = new Creador_Envio_Retiro_Sucursal_Ejercicio_16();

        Metodo_Envio_Ejercicio_16 correo = creadorCorreo.crearParaDestino(destino);
        Metodo_Envio_Ejercicio_16 expreso = creadorExpreso.crearParaDestino(destino);
        Metodo_Envio_Ejercicio_16 retiro = creadorRetiro.crearParaDestino(destino);

        Cotizacion_Envio_Ejercicio_16 cotizacionCorreo = correo.cotizar(destino);
        Cotizacion_Envio_Ejercicio_16 cotizacionExpreso = expreso.cotizar(destino);
        Cotizacion_Envio_Ejercicio_16 cotizacionRetiro = retiro.cotizar(destino);

        System.out.println(cotizacionCorreo.getTransportista() + " | costo: $" + cotizacionCorreo.getCostoTotal()
                + " | dias: " + cotizacionCorreo.getDiasEstimados());
        System.out.println(cotizacionExpreso.getTransportista() + " | costo: $" + cotizacionExpreso.getCostoTotal()
                + " | dias: " + cotizacionExpreso.getDiasEstimados());
        System.out.println(cotizacionRetiro.getTransportista() + " | costo: $" + cotizacionRetiro.getCostoTotal()
                + " | dias: " + cotizacionRetiro.getDiasEstimados());

        Destino_Envio_Ejercicio_16 destinoInvalido = new Destino_Envio_Ejercicio_16(
                2, 100, "INTERNACIONAL", "Madrid", "28001", null);

        try {
            creadorExpreso.crearParaDestino(destinoInvalido);
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Destino rechazado: " + excepcion.getMessage());
        }
    }
}
