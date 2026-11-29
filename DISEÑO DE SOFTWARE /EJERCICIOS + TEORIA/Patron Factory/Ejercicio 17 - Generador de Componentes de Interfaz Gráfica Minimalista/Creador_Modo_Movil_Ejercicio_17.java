//Creador especializado que solo produce componentes para movil.
public class Creador_Modo_Movil_Ejercicio_17 extends Creador_Componentes_Interfaz_Ejercicio_17 {

    @Override
    public Componente_Interfaz_Ejercicio_17 crearComponente(
            Tipo_Componente_Interfaz_Ejercicio_17 tipo) {
        if (tipo == Tipo_Componente_Interfaz_Ejercicio_17.BOTON) {
            return new Boton_Movil_Ejercicio_17("Continuar");
        }

        return new Etiqueta_Movil_Ejercicio_17("Acceso a la biblioteca");
    }
}
