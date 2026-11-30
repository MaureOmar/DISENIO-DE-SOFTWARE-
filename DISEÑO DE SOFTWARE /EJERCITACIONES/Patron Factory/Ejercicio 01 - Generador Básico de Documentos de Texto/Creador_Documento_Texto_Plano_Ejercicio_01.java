//Creador concreto especializado en documentos de texto plano.
public class Creador_Documento_Texto_Plano_Ejercicio_01 extends Creador_Documento_Ejercicio_01 {

    @Override
    public Documento_Ejercicio_01 crearDocumento() {
        return new Documento_Texto_Plano_Ejercicio_01();
    }
}
