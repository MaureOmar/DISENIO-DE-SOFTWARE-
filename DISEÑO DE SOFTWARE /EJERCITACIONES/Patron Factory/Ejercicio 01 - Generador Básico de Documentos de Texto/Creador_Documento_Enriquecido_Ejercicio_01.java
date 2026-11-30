//Creador concreto especializado en documentos enriquecidos.
public class Creador_Documento_Enriquecido_Ejercicio_01 extends Creador_Documento_Ejercicio_01 {

    @Override
    public Documento_Ejercicio_01 crearDocumento() {
        return new Documento_Enriquecido_Ejercicio_01();
    }
}
