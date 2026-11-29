//Creador concreto para certificados de propiedad.
public class Creador_Titulo_Certificado_Ejercicio_20 extends Creador_Titulo_Propiedad_Ejercicio_20 {

    @Override
    protected Titulo_Propiedad_Ejercicio_20 crearProducto(
            Contexto_Titulo_Propiedad_Ejercicio_20 contexto) {
        return new Titulo_Propiedad_Certificado_Ejercicio_20(contexto);
    }
}
