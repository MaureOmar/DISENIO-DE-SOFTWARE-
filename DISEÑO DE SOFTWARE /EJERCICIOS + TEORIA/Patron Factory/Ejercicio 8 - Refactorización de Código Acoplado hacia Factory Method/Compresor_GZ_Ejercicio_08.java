//Producto concreto para archivos GZ.
public class Compresor_GZ_Ejercicio_08 implements Compresor_Archivos_Ejercicio_08 {

    @Override
    public void comprimir(String nombreArchivo) {
        System.out.println("Comprimiendo " + nombreArchivo + " en formato GZ.");
    }

    @Override
    public String obtenerFormato() {
        return "GZ";
    }
}
