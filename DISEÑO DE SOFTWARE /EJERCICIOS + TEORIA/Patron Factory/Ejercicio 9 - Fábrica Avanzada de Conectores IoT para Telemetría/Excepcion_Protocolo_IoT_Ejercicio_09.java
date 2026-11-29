//Excepcion especifica para errores durante la inicializacion de protocolos.
public class Excepcion_Protocolo_IoT_Ejercicio_09 extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public Excepcion_Protocolo_IoT_Ejercicio_09(String mensaje) {
        super(mensaje);
    }

    public Excepcion_Protocolo_IoT_Ejercicio_09(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
