//Observador concreto: usuario que sigue canales de streaming.
public class Seguidor_Canal_Ejercicio_17 implements Observador_Canal_Ejercicio_17 {

    private final String nombreUsuario;
    private int videosRecibidos;

    public Seguidor_Canal_Ejercicio_17(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    @Override
    public void nuevoVideoPublicado(Video_Publicado_Ejercicio_17 video) {
        videosRecibidos++;
        System.out.println("[NOTIFICACION " + nombreUsuario + "] Nuevo video en " + video.getCanal()
                + ": " + video.getTitulo() + " (" + video.getFecha() + ")");
    }

    public int getVideosRecibidos() {
        return videosRecibidos;
    }
}
