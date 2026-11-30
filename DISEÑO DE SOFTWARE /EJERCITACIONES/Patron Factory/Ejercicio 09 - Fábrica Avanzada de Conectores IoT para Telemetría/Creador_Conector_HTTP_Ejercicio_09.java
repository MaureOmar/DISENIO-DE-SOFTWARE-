//Creador concreto para construir conectores HTTP.
public class Creador_Conector_HTTP_Ejercicio_09 extends Creador_Conector_IoT_Ejercicio_09 {

    @Override
    protected Conector_IoT_Ejercicio_09 crearConector(
            Configuracion_Conector_IoT_Ejercicio_09 configuracion) {
        return new Conector_HTTP_Ejercicio_09(configuracion);
    }
}
