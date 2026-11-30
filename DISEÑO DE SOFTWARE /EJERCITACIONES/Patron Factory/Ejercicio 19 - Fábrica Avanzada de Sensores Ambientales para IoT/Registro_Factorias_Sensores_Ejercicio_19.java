import java.util.concurrent.ConcurrentHashMap;

//Registro que admite nuevas factorias durante la ejecucion.
public class Registro_Factorias_Sensores_Ejercicio_19 {

    private final ConcurrentHashMap<String, Creador_Sensor_Ambiental_Ejercicio_19> factorias =
            new ConcurrentHashMap<>();
    private final Metricas_Sensores_Ejercicio_19 metricas;

    public Registro_Factorias_Sensores_Ejercicio_19(Metricas_Sensores_Ejercicio_19 metricas) {
        this.metricas = metricas;
    }

    public void registrarFactoria(String protocolo, Creador_Sensor_Ambiental_Ejercicio_19 creador) {
        if (protocolo == null || protocolo.isBlank() || creador == null) {
            throw new IllegalArgumentException("El protocolo y la factoria deben ser validos.");
        }

        factorias.put(protocolo.toUpperCase(), creador);
    }

    public Sensor_Ambiental_Ejercicio_19 crearSensor(String protocolo,
                                                     Configuracion_Sensor_Ejercicio_19 configuracion) {
        String clave = protocolo.toUpperCase();
        Creador_Sensor_Ambiental_Ejercicio_19 creador = factorias.get(clave);

        if (creador == null) {
            throw new Excepcion_Hardware_Ejercicio_19("No existe una factoria para " + protocolo + ".");
        }

        Sensor_Ambiental_Ejercicio_19 sensor = creador.crearEInicializar(configuracion);
        metricas.registrarEstado(clave, sensor.obtenerEstado());
        return sensor;
    }

    public int obtenerCantidadFactorias() {
        return factorias.size();
    }
}
