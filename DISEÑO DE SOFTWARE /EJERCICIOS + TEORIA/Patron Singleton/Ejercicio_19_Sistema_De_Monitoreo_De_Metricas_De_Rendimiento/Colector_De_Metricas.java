import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public class Colector_De_Metricas {

    public static final int MAXIMO_METRICAS = 20;

    //La instancia unica se crea al cargar la clase y no puede duplicarse.
    private static final Colector_De_Metricas Instancia = new Colector_De_Metricas();

    private final ConcurrentHashMap<String, Metrica_Rendimiento> metricas = new ConcurrentHashMap<>();

    //Este bloqueo solo se usa al crear metricas, no al sumar cada medicion.
    private final Object bloqueoCreacion = new Object();

    private Colector_De_Metricas() {
    }

    public static Colector_De_Metricas getInstancia() {
        return Instancia;
    }

    public boolean registrarContador(String nombre, long incremento) {
        if (nombre == null || nombre.isBlank() || incremento < 0) {
            return false;
        }

        Metrica_Rendimiento metrica = obtenerOCrearMetrica(nombre.trim());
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

        Metrica_Rendimiento metrica = obtenerOCrearMetrica(nombre.trim());
        if (metrica == null) {
            return false;
        }

        metrica.sumarLatencia(nanos);
        return true;
    }

    public int obtenerCantidadMetricas() {
        return metricas.size();
    }

    private Metrica_Rendimiento obtenerOCrearMetrica(String nombre) {
        Metrica_Rendimiento metrica = metricas.get(nombre);
        if (metrica != null) {
            return metrica;
        }

        synchronized (bloqueoCreacion) {
            metrica = metricas.get(nombre);
            if (metrica != null) {
                return metrica;
            }

            //El limite evita que el mapa crezca sin control.
            if (metricas.size() >= MAXIMO_METRICAS) {
                return null;
            }

            metrica = new Metrica_Rendimiento();
            metricas.put(nombre, metrica);
            return metrica;
        }
    }

    public String exportarResumen() {
        //La copia ordenada permite presentar un resumen estable y facil de leer.
        Map<String, Metrica_Rendimiento> copiaOrdenada = new TreeMap<>(metricas);
        StringBuilder resumen = new StringBuilder();

        for (Map.Entry<String, Metrica_Rendimiento> entrada : copiaOrdenada.entrySet()) {
            Metrica_Rendimiento metrica = entrada.getValue();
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
