//Producto concreto para archivos TAR.
public class Compresor_TAR_Ejercicio_08 implements Compresor_Archivos_Ejercicio_08 {

    @Override
    public void comprimir(String nombreArchivo) {
        System.out.println("Comprimiendo " + nombreArchivo + " en formato TAR.");
    }

    @Override
    public String obtenerFormato() {
        return "TAR";
    }
}
