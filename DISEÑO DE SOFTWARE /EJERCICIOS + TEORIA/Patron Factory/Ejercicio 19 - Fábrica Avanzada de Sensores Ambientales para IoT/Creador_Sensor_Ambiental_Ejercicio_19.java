//Creador base que encapsula la creacion y el manejo de errores de hardware.
public abstract class Creador_Sensor_Ambiental_Ejercicio_19 {

    public final Sensor_Ambiental_Ejercicio_19 crearEInicializar(
            Configuracion_Sensor_Ejercicio_19 configuracion) {
        try {
            if (configuracion == null) {
                throw new IllegalArgumentException("La configuracion del sensor no puede ser nula.");
            }

            Sensor_Ambiental_Ejercicio_19 sensor = crearSensor(configuracion);
            sensor.inicializar();
            return sensor;
        } catch (Excepcion_Hardware_Ejercicio_19 excepcion) {
            throw excepcion;
        } catch (RuntimeException excepcion) {
            throw new Excepcion_Hardware_Ejercicio_19(
                    "No se pudo inicializar el sensor: " + excepcion.getMessage(), excepcion);
        }
    }

    protected abstract Sensor_Ambiental_Ejercicio_19 crearSensor(
            Configuracion_Sensor_Ejercicio_19 configuracion);
}
