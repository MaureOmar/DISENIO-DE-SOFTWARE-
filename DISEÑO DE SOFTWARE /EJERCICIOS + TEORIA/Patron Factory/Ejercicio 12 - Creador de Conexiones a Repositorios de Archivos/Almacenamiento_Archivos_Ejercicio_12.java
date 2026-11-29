//Producto comun para los distintos repositorios de archivos.
public interface Almacenamiento_Archivos_Ejercicio_12 {

    void guardar(String nombreArchivo, String contenido);

    String recuperar(String nombreArchivo);

    boolean existe(String nombreArchivo);
}
