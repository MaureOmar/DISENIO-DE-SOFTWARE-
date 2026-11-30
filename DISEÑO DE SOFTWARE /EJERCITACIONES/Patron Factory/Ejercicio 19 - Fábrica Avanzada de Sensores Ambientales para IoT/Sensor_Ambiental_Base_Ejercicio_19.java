//Base sincronizada que controla el ciclo de vida del sensor.
public abstract class Sensor_Ambiental_Base_Ejercicio_19 implements Sensor_Ambiental_Ejercicio_19 {

    private final Configuracion_Sensor_Ejercicio_19 configuracion;
    private String estado = "NO_INICIALIZADO";

    protected Sensor_Ambiental_Base_Ejercicio_19(Configuracion_Sensor_Ejercicio_19 configuracion) {
        this.configuracion = configuracion;
    }

    @Override
    public synchronized void inicializar() {
        estado = "INICIALIZADO";
    }

    @Override
    public synchronized double leerValor() {
        if (!"INICIALIZADO".equals(estado)) {
            throw new Excepcion_Hardware_Ejercicio_19("El sensor debe inicializarse antes de leer.");
        }

        //Simula la lectura deterministica de la direccion configurada.
        return Math.abs(configuracion.getDireccionMemoria().hashCode() % 500) / 10.0;
    }

    @Override
    public synchronized String obtenerEstado() {
        return estado;
    }

    @Override
    public synchronized void cerrar() {
        estado = "CERRADO";
    }

    protected Configuracion_Sensor_Ejercicio_19 obtenerConfiguracion() {
        return configuracion;
    }
}
