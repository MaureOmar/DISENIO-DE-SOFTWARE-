//Base común que controla el estado y la sincronizacion de cada conector.
public abstract class Conector_IoT_Base_Ejercicio_09 implements Conector_IoT_Ejercicio_09 {

    private final Configuracion_Conector_IoT_Ejercicio_09 configuracion;
    private String estado = "NO_INICIALIZADO";

    protected Conector_IoT_Base_Ejercicio_09(Configuracion_Conector_IoT_Ejercicio_09 configuracion) {
        this.configuracion = configuracion;
    }

    @Override
    public synchronized void inicializar() {
        estado = "INICIALIZADO";
    }

    @Override
    public synchronized void conectar() {
        if (!"INICIALIZADO".equals(estado)) {
            throw new Excepcion_Protocolo_IoT_Ejercicio_09("El conector debe inicializarse antes de conectar.");
        }

        estado = "CONECTADO";
    }

    @Override
    public synchronized void enviarTelemetria(String clave, double valor) {
        if (!"CONECTADO".equals(estado)) {
            throw new Excepcion_Protocolo_IoT_Ejercicio_09("El conector no esta conectado.");
        }

        System.out.println(configuracion.getProtocolo() + " - " + clave + ": " + valor);
    }

    @Override
    public synchronized String obtenerEstado() {
        return estado;
    }

    @Override
    public synchronized void cerrar() {
        estado = "CERRADO";
    }

    protected Configuracion_Conector_IoT_Ejercicio_09 obtenerConfiguracion() {
        return configuracion;
    }
}
