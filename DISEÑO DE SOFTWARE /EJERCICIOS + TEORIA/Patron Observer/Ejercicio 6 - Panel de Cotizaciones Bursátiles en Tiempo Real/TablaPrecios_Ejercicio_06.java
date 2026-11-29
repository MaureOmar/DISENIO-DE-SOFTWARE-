//Observador concreto: tabla de precios.
public class TablaPrecios_Ejercicio_06 implements Observador_Cotizacion_Ejercicio_06 {

    @Override
    public void precioActualizado(String simbolo, double precioAnterior, double precioNuevo,
                                  double variacionPorcentual) {
        System.out.println("[TABLA] " + simbolo + " | Precio: " + precioNuevo
                + " | Cambio: " + String.format("%.2f", variacionPorcentual) + "%");
    }
}
