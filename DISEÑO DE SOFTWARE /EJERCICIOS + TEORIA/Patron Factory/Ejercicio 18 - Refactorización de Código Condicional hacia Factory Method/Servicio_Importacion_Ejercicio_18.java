import java.util.List;

//Logica de negocio: solicita el importador al creador y procesa el contenido.
public class Servicio_Importacion_Ejercicio_18 {

    private final Creador_Importador_Ejercicio_18 creador;

    public Servicio_Importacion_Ejercicio_18(Creador_Importador_Ejercicio_18 creador) {
        this.creador = creador;
    }

    public List<String> importarContenido(String contenido) {
        Importador_Datos_Ejercicio_18 importador = creador.crearImportador();
        System.out.println("Importando datos en formato " + importador.obtenerFormato());
        return importador.importar(contenido);
    }
}
