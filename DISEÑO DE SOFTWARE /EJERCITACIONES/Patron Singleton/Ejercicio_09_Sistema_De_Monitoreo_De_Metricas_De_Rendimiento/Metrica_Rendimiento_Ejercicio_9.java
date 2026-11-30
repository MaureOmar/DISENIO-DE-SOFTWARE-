import java.util.concurrent.atomic.LongAdder;

public class Metrica_Rendimiento_Ejercicio_9 {

    //LongAdder reduce la contencion cuando muchos hilos actualizan la misma metrica.
    private final LongAdder totalIncrementos = new LongAdder();
    private final LongAdder tiempoTotalNanos = new LongAdder();
    private final LongAdder cantidadLatencias = new LongAdder();

    public void sumarContador(long incremento) {
        totalIncrementos.add(incremento);
    }

    public void sumarLatencia(long nanos) {
        tiempoTotalNanos.add(nanos);
        cantidadLatencias.increment();
    }

    public long obtenerTotalIncrementos() {
        return totalIncrementos.sum();
    }

    public long obtenerTiempoTotalNanos() {
        return tiempoTotalNanos.sum();
    }

    public long obtenerCantidadLatencias() {
        return cantidadLatencias.sum();
    }

    public double obtenerLatenciaPromedioMilisegundos() {
        if (cantidadLatencias.sum() == 0) {
            return 0;
        }

        double promedioNanos = tiempoTotalNanos.sum() / (double) cantidadLatencias.sum();
        return promedioNanos / 1_000_000.0;
    }
}
