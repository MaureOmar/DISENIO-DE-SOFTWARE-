import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;

//Sujeto Observable: la cotizacion de una accion notifica los cambios de precio.
public class CotizacionAccion_Ejercicio_06 {

    //CopyOnWriteArrayList permite agregar y quitar suscriptores sin conflictos entre hilos.
    private final List<Observador_Cotizacion_Ejercicio_06> observadores = new CopyOnWriteArrayList<>();
    private final String simbolo;
    private double precioActual;

    public CotizacionAccion_Ejercicio_06(String simbolo, double precioInicial) {
        this.simbolo = simbolo;
        this.precioActual = precioInicial;
    }

    //Registra un observador de forma segura para uso concurrente.
    public void registrarObservador(Observador_Cotizacion_Ejercicio_06 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Observador registrado para " + simbolo);
        }
    }

    //Elimina un observador de forma segura para uso concurrente.
    public void removerObservador(Observador_Cotizacion_Ejercicio_06 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Observador eliminado de " + simbolo);
        }
    }

    //Actualiza el precio, calcula la variacion y notifica de inmediato.
    public synchronized void actualizarPrecio(double nuevoPrecio) {
        double precioAnterior = precioActual;
        this.precioActual = nuevoPrecio;

        double variacion = 0.0;
        if (precioAnterior > 0.0) {
            variacion = ((nuevoPrecio - precioAnterior) / precioAnterior) * 100.0;
        }

        System.out.println(simbolo + " paso de " + precioAnterior + " a " + nuevoPrecio
                + " (" + String.format("%.2f", variacion) + "%)");

        for (Observador_Cotizacion_Ejercicio_06 observador : observadores) {
            observador.precioActualizado(simbolo, precioAnterior, nuevoPrecio, variacion);
        }
    }

    public String getSimbolo() {
        return simbolo;
    }

    public double getPrecioActual() {
        return precioActual;
    }
}
