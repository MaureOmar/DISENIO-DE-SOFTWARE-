import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//Producto concreto para archivos XML.
public class Importador_XML_Ejercicio_18 implements Importador_Datos_Ejercicio_18 {

    private static final Pattern VALOR_XML = Pattern.compile(">([^<>]+)<");

    @Override
    public List<String> importar(String contenido) {
        List<String> valores = new ArrayList<>();
        if (contenido == null || contenido.isBlank()) {
            return valores;
        }

        Matcher coincidencia = VALOR_XML.matcher(contenido);
        while (coincidencia.find()) {
            String valor = coincidencia.group(1).trim();
            if (!valor.isEmpty()) {
                valores.add(valor);
            }
        }

        return List.copyOf(valores);
    }

    @Override
    public String obtenerFormato() {
        return "XML";
    }
}
