//Observador concreto: tabla con las cotizaciones.
public class Tabla_Divisas_Ejercicio_16 implements Observador_Divisa_Ejercicio_16 {

    @Override
    public void cotizacionActualizada(String codigoMoneda, double valorAnterior, double valorNuevo,
                                      double diferenciaPorcentual) {
        System.out.println("[TABLA DIVISAS] " + codigoMoneda + " | Cotizacion: " + valorNuevo
                + " | Variacion: " + String.format("%.2f", diferenciaPorcentual) + "%");
    }
}
