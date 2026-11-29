import java.util.Arrays;
import java.util.List;

//Producto concreto para archivos CSV.
public class Importador_CSV_Ejercicio_18 implements Importador_Datos_Ejercicio_18 {

    @Override
    public List<String> importar(String contenido) {
        if (contenido == null || contenido.isBlank()) {
            return List.of();
        }

        return Arrays.stream(contenido.split(","))
                .map(String::trim)
                .filter(valor -> !valor.isEmpty())
                .toList();
    }

    @Override
    public String obtenerFormato() {
        return "CSV";
    }
}
