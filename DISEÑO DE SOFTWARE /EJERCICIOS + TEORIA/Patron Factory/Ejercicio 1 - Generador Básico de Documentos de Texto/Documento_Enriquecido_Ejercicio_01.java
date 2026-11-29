//Producto concreto para documentos enriquecidos.
public class Documento_Enriquecido_Ejercicio_01 implements Documento_Ejercicio_01 {

    @Override
    public void abrir() {
        System.out.println("Abriendo documento enriquecido con formato y estilos...");
    }

    @Override
    public String obtenerTipo() {
        return "Documento enriquecido";
    }
}
