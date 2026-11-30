//Observador concreto: servicio de notificaciones por correo.
public class NotificadorCorreo_Ejercicio_08 implements Observador_Tarea_Ejercicio_08 {

    private final String correoResponsable;

    public NotificadorCorreo_Ejercicio_08(String correoResponsable) {
        this.correoResponsable = correoResponsable;
    }

    @Override
    public void tareaActualizada(String tituloTarea, Estado_Tarea_Ejercicio_08 estadoAnterior,
                                  Estado_Tarea_Ejercicio_08 estadoNuevo) {
        if (estadoNuevo == Estado_Tarea_Ejercicio_08.COMPLETADA) {
            System.out.println("[CORREO] Enviando aviso de tarea completada a " + correoResponsable
                    + " | Tarea: " + tituloTarea);
        } else {
            System.out.println("[CORREO] Actualizacion de la tarea " + tituloTarea
                    + " (" + estadoNuevo + ") enviada a " + correoResponsable);
        }
    }
}
