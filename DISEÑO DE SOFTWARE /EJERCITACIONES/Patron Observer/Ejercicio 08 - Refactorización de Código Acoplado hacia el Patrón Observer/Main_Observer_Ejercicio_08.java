public class Main_Observer_Ejercicio_08 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 08 | OBSERVER | Refactorización de Código Acoplado hacia el Patrón Observer ===");
        //La tarea no importa ningun servicio concreto: solo usa la interfaz Observer.
        Tarea_Ejercicio_08 tarea = new Tarea_Ejercicio_08("Migrar base de datos");

        NotificadorCorreo_Ejercicio_08 notificadorCorreo = new NotificadorCorreo_Ejercicio_08("equipo@empresa.com");
        ServicioEstadisticas_Ejercicio_08 estadisticas = new ServicioEstadisticas_Ejercicio_08();

        tarea.registrarObservador(notificadorCorreo);
        tarea.registrarObservador(estadisticas);

        tarea.cambiarEstado(Estado_Tarea_Ejercicio_08.EN_PROGRESO);
        tarea.cambiarEstado(Estado_Tarea_Ejercicio_08.COMPLETADA);

        //Un observador nuevo se agrega sin tocar el codigo de la tarea.
        tarea.registrarObservador(new ServicioEstadisticas_Ejercicio_08());
        tarea.cambiarEstado(Estado_Tarea_Ejercicio_08.EN_PROGRESO);

        tarea.removerObservador(notificadorCorreo);
        tarea.cambiarEstado(Estado_Tarea_Ejercicio_08.COMPLETADA);

        System.out.println("Estado final: " + tarea.getEstado());
        System.out.println("Tareas completadas contabilizadas: "
                + estadisticas.getCantidadTareas(Estado_Tarea_Ejercicio_08.COMPLETADA));
    }
}
