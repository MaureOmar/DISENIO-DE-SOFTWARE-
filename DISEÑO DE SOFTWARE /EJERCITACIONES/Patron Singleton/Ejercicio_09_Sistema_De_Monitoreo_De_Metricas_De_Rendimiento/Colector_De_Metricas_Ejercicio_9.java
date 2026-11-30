import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public class Colector_De_Metricas_Ejercicio_9 {

    public static final int MAXIMO_METRICAS = 25;

    //La instancia se crea una sola vez cuando Java carga la clase.
    private static final Colector_De_Metricas_Ejercicio_9 Instancia = new Colector_De_Metricas_Ejercicio_9();

    private final ConcurrentHashMap<String, Metrica_Rendimiento_Ejercicio_9> metricas = new ConcurrentHashMap<>();

    //El bloqueo se usa solo para crear nombres nuevos, no para sumar mediciones.
    private final Object bloqueoCreacion = new Object();

    private Colector_De_Metricas_Ejercicio_9() {
    }

    public static Colector_De_Metricas_Ejercicio_9 getInstancia() {
        return Instancia;
    }

    public boolean registrarContador(String nombre, long incremento) {
        if (nombre == null || nombre.isBlank() || incremento < 0) {
            return false;
        }

        Metrica_Rendimiento_Ejercicio_9 metrica = obtenerOCrearMetrica(nombre.trim());
        if (metrica == null) {
            return false;
        }

        metrica.sumarContador(incremento);
        return true;
    }

    public boolean registrarLatencia(String nombre, long nanos) {
        if (nombre == null || nombre.isBlank() || nanos < 0) {
            return false;
        }

        Metrica_Rendimiento_Ejercicio_9 metrica = obtenerOCrearMetrica(nombre.trim());
        if (metrica == null) {
            return false;
        }

        metrica.sumarLatencia(nanos);
        return true;
    }

    public int obtenerCantidadMetricas() {
        return metricas.size();
    }

    private Metrica_Rendimiento_Ejercicio_9 obtenerOCrearMetrica(String nombre) {
        Metrica_Rendimiento_Ejercicio_9 metrica = metricas.get(nombre);
        if (metrica != null) {
            return metrica;
        }

        synchronized (bloqueoCreacion) {
            metrica = metricas.get(nombre);
            if (metrica != null) {
                return metrica;
            }

            //Al alcanzar el limite se rechaza la metrica nueva y se informa con false.
            //Esto evita perder datos existentes y mantiene acotada la memoria.
            if (metricas.size() >= MAXIMO_METRICAS) {
                return null;
            }

            metrica = new Metrica_Rendimiento_Ejercicio_9();
            metricas.put(nombre, metrica);
            return metrica;
        }
    }

    public String exportarResumen() {
        //La copia ordenada ofrece un resumen estable mientras el sistema sigue operando.
        Map<String, Metrica_Rendimiento_Ejercicio_9> copiaOrdenada = new TreeMap<>(metricas);
        StringBuilder resumen = new StringBuilder();

        for (Map.Entry<String, Metrica_Rendimiento_Ejercicio_9> entrada : copiaOrdenada.entrySet()) {
            Metrica_Rendimiento_Ejercicio_9 metrica = entrada.getValue();
            resumen.append("Metrica: ").append(entrada.getKey())
                    .append(" | contador: ").append(metrica.obtenerTotalIncrementos())
                    .append(" | latencia promedio: ")
                    .append(metrica.obtenerLatenciaPromedioMilisegundos())
                    .append(" ms\n");
        }

        if (resumen.isEmpty()) {
            return "Todavia no hay metricas registradas.";
        }

        return resumen.toString();
    }
}
