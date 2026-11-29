import java.util.HashMap;
import java.util.Map;

//Clase auxiliar que representa un evento publicado en el bus.
public class Evento_Ejercicio_09 {

    private final Tipo_Evento_Ejercicio_09 tipo;
    private final String descripcion;
    private final Map<String, String> datos;

    public Evento_Ejercicio_09(Tipo_Evento_Ejercicio_09 tipo, String descripcion,
                               Map<String, String> datos) {
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.datos = new HashMap<>(datos);
    }

    public Tipo_Evento_Ejercicio_09 getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Map<String, String> getDatos() {
        return datos;
    }
}
