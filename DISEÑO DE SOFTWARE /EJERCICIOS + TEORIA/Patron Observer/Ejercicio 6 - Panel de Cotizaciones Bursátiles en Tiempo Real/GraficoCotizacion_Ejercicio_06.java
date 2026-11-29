//Observador concreto: grafico de la accion.
public class GraficoCotizacion_Ejercicio_06 implements Observador_Cotizacion_Ejercicio_06 {

    @Override
    public void precioActualizado(String simbolo, double precioAnterior, double precioNuevo,
                                  double variacionPorcentual) {
        System.out.println("[GRAFICO] " + simbolo + " | Anterior: " + precioAnterior
                + " | Actual: " + precioNuevo + " | Variacion: "
                + String.format("%.2f", variacionPorcentual) + "%");
    }
}
