import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;

//Sujeto Observable: la cotizacion de una moneda notifica los cambios de valor.
public class Cotizacion_Divisa_Ejercicio_16 {

    //Los suscriptores se administran de forma segura ante la concurrencia.
    private final List<Observador_Divisa_Ejercicio_16> observadores = new CopyOnWriteArrayList<>();
    private final String codigoMoneda;
    private double valor;

    public Cotizacion_Divisa_Ejercicio_16(String codigoMoneda, double valorInicial) {
        this.codigoMoneda = codigoMoneda;
        this.valor = valorInicial;
    }

    //Registra un observador del panel financiero.
    public void registrarObservador(Observador_Divisa_Ejercicio_16 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Observador registrado para " + codigoMoneda);
        }
    }

    //Elimina un observador del panel financiero.
    public void removerObservador(Observador_Divisa_Ejercicio_16 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Observador eliminado de " + codigoMoneda);
        }
    }

    //Actualiza el valor de la moneda y calcula la diferencia porcentual.
    public synchronized void actualizarValor(double nuevoValor) {
        double valorAnterior = this.valor;
        this.valor = nuevoValor;

        double diferencia = 0.0;
        if (valorAnterior > 0.0) {
            diferencia = ((nuevoValor - valorAnterior) / valorAnterior) * 100.0;
        }

        System.out.println(codigoMoneda + " paso de " + valorAnterior + " a " + nuevoValor
                + " (" + String.format("%.2f", diferencia) + "%)");

        for (Observador_Divisa_Ejercicio_16 observador : observadores) {
            observador.cotizacionActualizada(codigoMoneda, valorAnterior, nuevoValor, diferencia);
        }
    }

    public String getCodigoMoneda() {
        return codigoMoneda;
    }

    public double getValor() {
        return valor;
    }
}
