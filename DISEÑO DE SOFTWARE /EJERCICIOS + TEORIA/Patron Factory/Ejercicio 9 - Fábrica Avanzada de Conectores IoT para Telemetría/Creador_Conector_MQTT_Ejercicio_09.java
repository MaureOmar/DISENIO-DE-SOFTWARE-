//Creador concreto para construir conectores MQTT.
public class Creador_Conector_MQTT_Ejercicio_09 extends Creador_Conector_IoT_Ejercicio_09 {

    @Override
    protected Conector_IoT_Ejercicio_09 crearConector(
            Configuracion_Conector_IoT_Ejercicio_09 configuracion) {
        return new Conector_MQTT_Ejercicio_09(configuracion);
    }
}
