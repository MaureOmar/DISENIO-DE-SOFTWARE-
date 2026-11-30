//Producto concreto para sensores conectados mediante ModBus.
public class Sensor_ModBus_Ejercicio_19 extends Sensor_Ambiental_Base_Ejercicio_19 {

    public Sensor_ModBus_Ejercicio_19(Configuracion_Sensor_Ejercicio_19 configuracion) {
        super(configuracion);
    }

    @Override
    public synchronized void inicializar() {
        try {
            int puerto = Integer.parseInt(obtenerConfiguracion().getPuerto());
            if (puerto < 1 || puerto > 65_535) {
                throw new Excepcion_Hardware_Ejercicio_19("El puerto ModBus debe estar entre 1 y 65535.");
            }
        } catch (NumberFormatException excepcion) {
            throw new Excepcion_Hardware_Ejercicio_19("ModBus requiere un puerto numerico.", excepcion);
        }

        super.inicializar();
        System.out.println("Sensor ModBus inicializado en " + obtenerConfiguracion().getPuerto());
    }
}
