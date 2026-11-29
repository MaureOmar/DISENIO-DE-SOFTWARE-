//Producto concreto para documentos de texto plano.
public class Documento_Texto_Plano_Ejercicio_01 implements Documento_Ejercicio_01 {

    @Override
    public void abrir() {
        System.out.println("Abriendo documento de texto plano...");
    }

    @Override
    public String obtenerTipo() {
        return "Texto plano";
    }
}
