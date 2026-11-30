//Creador concreto para sensores ModBus.
public class Creador_Sensor_ModBus_Ejercicio_19 extends Creador_Sensor_Ambiental_Ejercicio_19 {

    @Override
    protected Sensor_Ambiental_Ejercicio_19 crearSensor(
            Configuracion_Sensor_Ejercicio_19 configuracion) {
        return new Sensor_ModBus_Ejercicio_19(configuracion);
    }
}
