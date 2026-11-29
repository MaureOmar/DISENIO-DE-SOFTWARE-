//Observador concreto: grafico de las divisas.
public class Grafico_Divisas_Ejercicio_16 implements Observador_Divisa_Ejercicio_16 {

    @Override
    public void cotizacionActualizada(String codigoMoneda, double valorAnterior, double valorNuevo,
                                      double diferenciaPorcentual) {
        System.out.println("[GRAFICO DIVISAS] " + codigoMoneda + " | " + valorAnterior
                + " -> " + valorNuevo + " | " + String.format("%.2f", diferenciaPorcentual) + "%");
    }
}
