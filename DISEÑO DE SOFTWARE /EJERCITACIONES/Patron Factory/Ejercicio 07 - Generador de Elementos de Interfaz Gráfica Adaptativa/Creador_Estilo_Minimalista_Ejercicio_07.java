//Creador especializado que solo produce componentes minimalistas para movil.
public class Creador_Estilo_Minimalista_Ejercicio_07 extends Creador_Componentes_Visuales_Ejercicio_07 {

    @Override
    public Componente_Visual_Ejercicio_07 crearComponente(Tipo_Componente_Ejercicio_07 tipo) {
        if (tipo == Tipo_Componente_Ejercicio_07.BOTON) {
            return new Boton_Minimalista_Ejercicio_07("Continuar");
        }

        return new Campo_Texto_Minimalista_Ejercicio_07("Buscar");
    }
}
