//Producto concreto para archivos ZIP.
public class Compresor_ZIP_Ejercicio_08 implements Compresor_Archivos_Ejercicio_08 {

    @Override
    public void comprimir(String nombreArchivo) {
        System.out.println("Comprimiendo " + nombreArchivo + " en formato ZIP.");
    }

    @Override
    public String obtenerFormato() {
        return "ZIP";
    }
}
