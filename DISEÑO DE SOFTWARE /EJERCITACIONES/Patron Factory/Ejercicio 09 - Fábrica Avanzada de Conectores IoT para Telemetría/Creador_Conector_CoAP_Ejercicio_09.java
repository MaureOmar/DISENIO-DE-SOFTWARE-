//Creador concreto para construir conectores CoAP.
public class Creador_Conector_CoAP_Ejercicio_09 extends Creador_Conector_IoT_Ejercicio_09 {

    @Override
    protected Conector_IoT_Ejercicio_09 crearConector(
            Configuracion_Conector_IoT_Ejercicio_09 configuracion) {
        return new Conector_CoAP_Ejercicio_09(configuracion);
    }
}
