//Observador concreto: alerta por volatilidad.
public class AlertaVolatilidad_Ejercicio_06 implements Observador_Cotizacion_Ejercicio_06 {

    private final double umbralVariacion;

    public AlertaVolatilidad_Ejercicio_06(double umbralVariacion) {
        this.umbralVariacion = umbralVariacion;
    }

    @Override
    public void precioActualizado(String simbolo, double precioAnterior, double precioNuevo,
                                  double variacionPorcentual) {
        if (Math.abs(variacionPorcentual) >= umbralVariacion) {
            System.out.println("[ALERTA] Alta volatilidad en " + simbolo + ": "
                    + String.format("%.2f", variacionPorcentual) + "%");
        } else {
            System.out.println("[ALERTA] Volatilidad normal en " + simbolo);
        }
    }
}
