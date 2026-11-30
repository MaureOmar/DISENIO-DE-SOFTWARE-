//Creador concreto para titulos de inscripcion registral.
public class Creador_Titulo_Registral_Ejercicio_20 extends Creador_Titulo_Propiedad_Ejercicio_20 {

    @Override
    protected Titulo_Propiedad_Ejercicio_20 crearProducto(
            Contexto_Titulo_Propiedad_Ejercicio_20 contexto) {
        return new Titulo_Propiedad_Registral_Ejercicio_20(contexto);
    }
}
