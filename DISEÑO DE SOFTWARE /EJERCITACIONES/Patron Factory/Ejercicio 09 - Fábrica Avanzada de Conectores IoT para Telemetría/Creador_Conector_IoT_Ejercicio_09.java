//Creador base: encapsula el manejo de excepciones durante la creacion e inicializacion.
public abstract class Creador_Conector_IoT_Ejercicio_09 {

    public final Conector_IoT_Ejercicio_09 crearEInicializar(
            Configuracion_Conector_IoT_Ejercicio_09 configuracion) {
        try {
            if (configuracion == null) {
                throw new IllegalArgumentException("La configuracion del conector no puede ser nula.");
            }

            Conector_IoT_Ejercicio_09 conector = crearConector(configuracion);
            conector.inicializar();
            return conector;
        } catch (Excepcion_Protocolo_IoT_Ejercicio_09 excepcion) {
            throw excepcion;
        } catch (RuntimeException excepcion) {
            throw new Excepcion_Protocolo_IoT_Ejercicio_09(
                    "No se pudo inicializar el conector: " + excepcion.getMessage(), excepcion);
        }
    }

    protected abstract Conector_IoT_Ejercicio_09 crearConector(
            Configuracion_Conector_IoT_Ejercicio_09 configuracion);
}
