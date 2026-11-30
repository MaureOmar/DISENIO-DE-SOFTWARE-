//Interfaz Observer comun para notificar los cambios de estado de una tarea.
public interface Observador_Tarea_Ejercicio_08 {

    void tareaActualizada(String tituloTarea, Estado_Tarea_Ejercicio_08 estadoAnterior,
                           Estado_Tarea_Ejercicio_08 estadoNuevo);
}
