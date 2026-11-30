import java.util.concurrent.ConcurrentHashMap;

//Producto concreto para almacenamiento en disco local.
public class Almacenamiento_Local_Ejercicio_12 implements Almacenamiento_Archivos_Ejercicio_12 {

    private final String directorio;
    private final ConcurrentHashMap<String, String> archivos = new ConcurrentHashMap<>();

    public Almacenamiento_Local_Ejercicio_12(String directorio) {
        this.directorio = directorio;
    }

    @Override
    public void guardar(String nombreArchivo, String contenido) {
        archivos.put(nombreArchivo, contenido);
        System.out.println("Archivo guardado localmente en " + directorio + "/" + nombreArchivo);
    }

    @Override
    public String recuperar(String nombreArchivo) {
        return archivos.get(nombreArchivo);
    }

    @Override
    public boolean existe(String nombreArchivo) {
        return archivos.containsKey(nombreArchivo);
    }
}
