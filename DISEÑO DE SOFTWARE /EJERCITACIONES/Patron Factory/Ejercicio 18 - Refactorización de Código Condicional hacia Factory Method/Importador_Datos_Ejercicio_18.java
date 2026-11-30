import java.util.List;

//Producto comun para los formatos de importacion.
public interface Importador_Datos_Ejercicio_18 {

    List<String> importar(String contenido);

    String obtenerFormato();
}
