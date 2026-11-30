import java.util.concurrent.ConcurrentHashMap;

//Metricas concurrentes del estado operativo de los sensores.
public class Metricas_Sensores_Ejercicio_19 {

    private final ConcurrentHashMap<String, String> estadosPorProtocolo = new ConcurrentHashMap<>();

    public void registrarEstado(String protocolo, String estado) {
        estadosPorProtocolo.put(protocolo.toUpperCase(), estado);
    }

    public String obtenerEstado(String protocolo) {
        return estadosPorProtocolo.get(protocolo.toUpperCase());
    }

    public int obtenerCantidadProtocolos() {
        return estadosPorProtocolo.size();
    }
}
