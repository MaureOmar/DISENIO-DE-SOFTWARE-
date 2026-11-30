import java.util.HashMap;
import java.util.Map;

//Observador concreto: servicio de estadisticas del proyecto.
public class ServicioEstadisticas_Ejercicio_08 implements Observador_Tarea_Ejercicio_08 {

    private final Map<Estado_Tarea_Ejercicio_08, Integer> tareasPorEstado = new HashMap<>();

    @Override
    public void tareaActualizada(String tituloTarea, Estado_Tarea_Ejercicio_08 estadoAnterior,
                                  Estado_Tarea_Ejercicio_08 estadoNuevo) {
        tareasPorEstado.put(estadoNuevo, tareasPorEstado.getOrDefault(estadoNuevo, 0) + 1);
        System.out.println("[ESTADISTICAS] Tarea " + tituloTarea + " contabilizada en estado "
                + estadoNuevo + " | Total en " + estadoNuevo + ": " + tareasPorEstado.get(estadoNuevo));
    }

    public int getCantidadTareas(Estado_Tarea_Ejercicio_08 estado) {
        return tareasPorEstado.getOrDefault(estado, 0);
    }
}
