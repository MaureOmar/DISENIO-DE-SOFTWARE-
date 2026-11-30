//Interfaz Observer para el panel financiero de divisas.
public interface Observador_Divisa_Ejercicio_16 {

    void cotizacionActualizada(String codigoMoneda, double valorAnterior, double valorNuevo,
                               double diferenciaPorcentual);
}
