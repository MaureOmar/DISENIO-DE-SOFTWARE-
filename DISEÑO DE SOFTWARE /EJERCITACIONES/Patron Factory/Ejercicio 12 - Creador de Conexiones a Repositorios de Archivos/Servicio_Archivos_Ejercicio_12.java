//Logica de negocio: obtiene el repositorio mediante la factoria y trabaja con la interfaz.
public class Servicio_Archivos_Ejercicio_12 {

    private final Almacenamiento_Archivos_Ejercicio_12 almacenamiento;

    public Servicio_Archivos_Ejercicio_12(Creador_Almacenamiento_Ejercicio_12 creador) {
        this.almacenamiento = creador.crearAlmacenamiento();
    }

    public void guardarArchivo(String nombreArchivo, String contenido) {
        almacenamiento.guardar(nombreArchivo, contenido);
    }

    public String recuperarArchivo(String nombreArchivo) {
        return almacenamiento.recuperar(nombreArchivo);
    }
}
