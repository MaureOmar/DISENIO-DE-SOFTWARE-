//Registro inmutable de notificaciones exitosas e incidencias.
public class Registro_Notificaciones_Ejercicio_10 {

    private final java.util.List<String> exitos = new java.util.ArrayList<>();
    private final java.util.List<String> incidencias = new java.util.ArrayList<>();

    //Guarda una notificacion ejecutada correctamente.
    public synchronized void registrarExito(String mensaje) {
        exitos.add(mensaje);
    }

    //Guarda el error producido por un observador.
    public synchronized void registrarIncidencia(String mensaje) {
        incidencias.add(mensaje);
    }

    //Devuelve una copia inmutable de los exitos.
    public java.util.List<String> getExitos() {
        return java.util.List.copyOf(exitos);
    }

    //Devuelve una copia inmutable de las incidencias.
    public java.util.List<String> getIncidencias() {
        return java.util.List.copyOf(incidencias);
    }

    public int getCantidadExitos() {
        return exitos.size();
    }

    public int getCantidadIncidencias() {
        return incidencias.size();
    }
}
