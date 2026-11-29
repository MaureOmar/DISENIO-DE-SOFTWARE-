//Observador concreto: alerta por variacion fuerte de la moneda.
public class Alerta_Variacion_Ejercicio_16 implements Observador_Divisa_Ejercicio_16 {

    private final double umbralVariacion;

    public Alerta_Variacion_Ejercicio_16(double umbralVariacion) {
        this.umbralVariacion = umbralVariacion;
    }

    @Override
    public void cotizacionActualizada(String codigoMoneda, double valorAnterior, double valorNuevo,
                                      double diferenciaPorcentual) {
        if (Math.abs(diferenciaPorcentual) >= umbralVariacion) {
            System.out.println("[ALERTA DIVISAS] Variacion fuerte en " + codigoMoneda + ": "
                    + String.format("%.2f", diferenciaPorcentual) + "%");
        } else {
            System.out.println("[ALERTA DIVISAS] Variacion moderada en " + codigoMoneda);
        }
    }
}
