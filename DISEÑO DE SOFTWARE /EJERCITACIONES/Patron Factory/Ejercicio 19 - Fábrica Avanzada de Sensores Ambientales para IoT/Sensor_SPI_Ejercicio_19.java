//Producto concreto para sensores conectados mediante SPI.
public class Sensor_SPI_Ejercicio_19 extends Sensor_Ambiental_Base_Ejercicio_19 {

    public Sensor_SPI_Ejercicio_19(Configuracion_Sensor_Ejercicio_19 configuracion) {
        super(configuracion);
    }

    @Override
    public synchronized void inicializar() {
        if (!obtenerConfiguracion().getPuerto().matches("SPI-[0-9]+")) {
            throw new Excepcion_Hardware_Ejercicio_19("SPI requiere un puerto SPI valido.");
        }

        super.inicializar();
        System.out.println("Sensor SPI inicializado en " + obtenerConfiguracion().getPuerto());
    }
}
