import java.util.concurrent.ConcurrentHashMap;

//Registro central que permite incorporar nuevas factorias durante la ejecucion.
public class Registro_Factorias_IoT_Ejercicio_09 {

    private final ConcurrentHashMap<String, Creador_Conector_IoT_Ejercicio_09> factorias =
            new ConcurrentHashMap<>();
    private final Metricas_Conectores_IoT_Ejercicio_09 metricas;

    public Registro_Factorias_IoT_Ejercicio_09(Metricas_Conectores_IoT_Ejercicio_09 metricas) {
        this.metricas = metricas;
    }

    public void registrarFactoria(String protocolo, Creador_Conector_IoT_Ejercicio_09 creador) {
        if (protocolo == null || protocolo.isBlank() || creador == null) {
            throw new IllegalArgumentException("El protocolo y la factoria deben ser validos.");
        }

        factorias.put(protocolo.toUpperCase(), creador);
    }

    public Conector_IoT_Ejercicio_09 crearConector(String protocolo,
                                                  Configuracion_Conector_IoT_Ejercicio_09 configuracion) {
        String clave = protocolo.toUpperCase();
        Creador_Conector_IoT_Ejercicio_09 creador = factorias.get(clave);

        if (creador == null) {
            throw new Excepcion_Protocolo_IoT_Ejercicio_09("No existe una factoria para " + protocolo + ".");
        }

        Conector_IoT_Ejercicio_09 conector = creador.crearEInicializar(configuracion);
        metricas.registrarEstado(clave, conector.obtenerEstado());
        return conector;
    }

    public int obtenerCantidadFactorias() {
        return factorias.size();
    }
}
