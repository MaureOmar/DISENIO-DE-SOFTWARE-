import java.util.concurrent.ConcurrentHashMap;

//Registra el estado operativo de cada protocolo de forma segura para uso concurrente.
public class Metricas_Conectores_IoT_Ejercicio_09 {

    private final ConcurrentHashMap<String, String> estadosPorProtocolo = new ConcurrentHashMap<>();

    public void registrarEstado(String protocolo, String estado) {
        estadosPorProtocolo.put(protocolo, estado);
    }

    public String obtenerEstado(String protocolo) {
        return estadosPorProtocolo.get(protocolo);
    }

    public int obtenerCantidadProtocolos() {
        return estadosPorProtocolo.size();
    }
}
