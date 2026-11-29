//Excepcion especifica para errores de acceso al hardware.
public class Excepcion_Hardware_Ejercicio_19 extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public Excepcion_Hardware_Ejercicio_19(String mensaje) {
        super(mensaje);
    }

    public Excepcion_Hardware_Ejercicio_19(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
