import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Registro_Actividades_Biblioteca_Ejercicio_12 {

    //Esta clase combina estado y comportamiento; no es solo una coleccion estatica.
    private static final Registro_Actividades_Biblioteca_Ejercicio_12 Instancia = new Registro_Actividades_Biblioteca_Ejercicio_12();

    private final List<Actividad_Biblioteca_Ejercicio_12> actividades = new ArrayList<>();

    private Registro_Actividades_Biblioteca_Ejercicio_12() {
    }

    public static Registro_Actividades_Biblioteca_Ejercicio_12 getInstancia() {
        return Instancia;
    }

    public boolean registrarActividad(String sector, String descripcion) {
        if (sector == null || sector.isBlank() || descripcion == null || descripcion.isBlank()) {
            return false;
        }

        //La lista conserva el orden en que se incorporan los eventos.
        actividades.add(new Actividad_Biblioteca_Ejercicio_12(LocalDateTime.now(), sector, descripcion));
        return true;
    }

    public List<Actividad_Biblioteca_Ejercicio_12> obtenerHistorialCompleto() {
        //La copia impide modificar la coleccion interna desde una consulta.
        return List.copyOf(actividades);
    }

    public List<Actividad_Biblioteca_Ejercicio_12> filtrarPorSector(String sector) {
        List<Actividad_Biblioteca_Ejercicio_12> resultado = new ArrayList<>();

        for (Actividad_Biblioteca_Ejercicio_12 actividad : actividades) {
            if (actividad.getSector().equalsIgnoreCase(sector)) {
                resultado.add(actividad);
            }
        }

        return List.copyOf(resultado);
    }

    public int obtenerCantidadEventos() {
        return actividades.size();
    }
}
