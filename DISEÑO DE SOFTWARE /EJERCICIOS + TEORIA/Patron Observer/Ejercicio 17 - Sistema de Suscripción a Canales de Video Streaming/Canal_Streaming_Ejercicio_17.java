import java.util.ArrayList;
import java.util.List;

//Sujeto Observable: cada canal administra sus propios seguidores.
public class Canal_Streaming_Ejercicio_17 {

    private final String nombreCanal;
    private final List<Observador_Canal_Ejercicio_17> seguidores = new ArrayList<>();

    public Canal_Streaming_Ejercicio_17(String nombreCanal) {
        this.nombreCanal = nombreCanal;
    }

    //Permite que un usuario siga el canal.
    public void suscribirSeguidor(Observador_Canal_Ejercicio_17 seguidor) {
        if (seguidor != null && !seguidores.contains(seguidor)) {
            seguidores.add(seguidor);
            System.out.println("Usuario suscrito al canal " + nombreCanal);
        }
    }

    //Permite que un usuario deje de seguir el canal.
    public void cancelarSuscripcion(Observador_Canal_Ejercicio_17 seguidor) {
        if (seguidores.remove(seguidor)) {
            System.out.println("Usuario cancelo la suscripcion al canal " + nombreCanal);
        }
    }

    //Notifica a los seguidores del canal, sin depender de sus clases concretas.
    public void publicarVideo(String titulo, String fecha) {
        Video_Publicado_Ejercicio_17 video = new Video_Publicado_Ejercicio_17(titulo, nombreCanal, fecha);
        System.out.println("El canal " + nombreCanal + " publico: " + titulo);

        for (Observador_Canal_Ejercicio_17 seguidor : seguidores) {
            seguidor.nuevoVideoPublicado(video);
        }
    }

    public String getNombreCanal() {
        return nombreCanal;
    }

    public int getCantidadSeguidores() {
        return seguidores.size();
    }
}
