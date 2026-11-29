//Observador concreto: servicio de notificaciones del microservicio de usuarios.
public class Servicio_Notificaciones_Ejercicio_09 implements Observador_Evento_Ejercicio_09 {

    @Override
    public void eventoRecibido(Evento_Ejercicio_09 evento) {
        System.out.println("[SERVICIO NOTIFICACIONES] " + evento.getDescripcion()
                + " | Correo: " + evento.getDatos().get("correo"));
    }
}
