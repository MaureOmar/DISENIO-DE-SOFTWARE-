import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//Producto concreto para archivos JSON.
public class Importador_JSON_Ejercicio_18 implements Importador_Datos_Ejercicio_18 {

    private static final Pattern VALOR_JSON = Pattern.compile("\\\"([^\\\"]+)\\\"\\s*:\\s*\\\"([^\\\"]*)\\\"");

    @Override
    public List<String> importar(String contenido) {
        List<String> valores = new ArrayList<>();
        if (contenido == null || contenido.isBlank()) {
            return valores;
        }

        Matcher coincidencia = VALOR_JSON.matcher(contenido);
        while (coincidencia.find()) {
            valores.add(coincidencia.group(2));
        }

        return List.copyOf(valores);
    }

    @Override
    public String obtenerFormato() {
        return "JSON";
    }
}
