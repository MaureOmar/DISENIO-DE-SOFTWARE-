import java.util.concurrent.ConcurrentHashMap;

//Producto concreto para un repositorio en la nube.
public class Almacenamiento_Nube_Ejercicio_12 implements Almacenamiento_Archivos_Ejercicio_12 {

    private final String direccionServidor;
    private final ConcurrentHashMap<String, String> archivosRemotos = new ConcurrentHashMap<>();

    public Almacenamiento_Nube_Ejercicio_12(String direccionServidor) {
        this.direccionServidor = direccionServidor;
    }

    @Override
    public void guardar(String nombreArchivo, String contenido) {
        archivosRemotos.put(nombreArchivo, contenido);
        System.out.println("Archivo enviado a la nube " + direccionServidor + "/" + nombreArchivo);
    }

    @Override
    public String recuperar(String nombreArchivo) {
        return archivosRemotos.get(nombreArchivo);
    }

    @Override
    public boolean existe(String nombreArchivo) {
        return archivosRemotos.containsKey(nombreArchivo);
    }
}
