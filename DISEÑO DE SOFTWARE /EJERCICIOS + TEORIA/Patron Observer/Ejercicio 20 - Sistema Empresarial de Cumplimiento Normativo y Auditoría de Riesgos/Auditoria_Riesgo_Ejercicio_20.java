import java.util.ArrayList;
import java.util.List;

//Registro inmutable de notificaciones exitosas e incidencias del sistema.
public class Auditoria_Riesgo_Ejercicio_20 {

    private final List<String> notificacionesExitosas = new ArrayList<>();
    private final List<String> incidencias = new ArrayList<>();

    //Guarda una notificacion procesada correctamente.
    public synchronized void registrarNotificacion(String mensaje) {
        notificacionesExitosas.add(mensaje);
    }

    //Guarda la incidencia producida por un observador.
    public synchronized void registrarIncidencia(String mensaje) {
        incidencias.add(mensaje);
    }

    //Devuelve una copia inmutable de las notificaciones exitosas.
    public List<String> getNotificacionesExitosas() {
        return List.copyOf(notificacionesExitosas);
    }

    //Devuelve una copia inmutable de las incidencias.
    public List<String> getIncidencias() {
        return List.copyOf(incidencias);
    }

    public int getCantidadNotificaciones() {
        return notificacionesExitosas.size();
    }

    public int getCantidadIncidencias() {
        return incidencias.size();
    }
}
