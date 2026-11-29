//Creador especializado que solo produce componentes con estilo oscuro.
public class Creador_Estilo_Oscuro_Ejercicio_07 extends Creador_Componentes_Visuales_Ejercicio_07 {

    @Override
    public Componente_Visual_Ejercicio_07 crearComponente(Tipo_Componente_Ejercicio_07 tipo) {
        if (tipo == Tipo_Componente_Ejercicio_07.BOTON) {
            return new Boton_Oscuro_Ejercicio_07("Confirmar");
        }

        return new Campo_Texto_Oscuro_Ejercicio_07("Usuario");
    }
}
