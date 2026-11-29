//Producto concreto para sensores conectados mediante I2C.
public class Sensor_I2C_Ejercicio_19 extends Sensor_Ambiental_Base_Ejercicio_19 {

    public Sensor_I2C_Ejercicio_19(Configuracion_Sensor_Ejercicio_19 configuracion) {
        super(configuracion);
    }

    @Override
    public synchronized void inicializar() {
        if (!obtenerConfiguracion().getPuerto().matches("GPIO-[0-9]+")) {
            throw new Excepcion_Hardware_Ejercicio_19("I2C requiere un puerto GPIO valido.");
        }

        super.inicializar();
        System.out.println("Sensor I2C inicializado en " + obtenerConfiguracion().getPuerto());
    }
}
