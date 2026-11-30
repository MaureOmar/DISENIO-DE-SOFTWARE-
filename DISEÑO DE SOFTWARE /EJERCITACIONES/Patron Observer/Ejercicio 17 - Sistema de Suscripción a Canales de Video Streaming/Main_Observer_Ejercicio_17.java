public class Main_Observer_Ejercicio_17 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 17 | OBSERVER | Sistema de Suscripción a Canales de Video Streaming ===");
        Canal_Streaming_Ejercicio_17 canalMusica = new Canal_Streaming_Ejercicio_17("Musica Pop");
        Canal_Streaming_Ejercicio_17 canalProgramacion = new Canal_Streaming_Ejercicio_17("Programacion");

        Seguidor_Canal_Ejercicio_17 usuarioOmar = new Seguidor_Canal_Ejercicio_17("Omar");
        Seguidor_Canal_Ejercicio_17 usuarioSandra = new Seguidor_Canal_Ejercicio_17("Sandra");
        Seguidor_Canal_Ejercicio_17 usuarioCarlos = new Seguidor_Canal_Ejercicio_17("Carlos");

        //Cada usuario sigue los canales que le interesan.
        canalMusica.suscribirSeguidor(usuarioOmar);
        canalMusica.suscribirSeguidor(usuarioCarlos);
        canalProgramacion.suscribirSeguidor(usuarioSandra);
        canalProgramacion.suscribirSeguidor(usuarioCarlos);

        //Solo los seguidores de cada canal reciben la notificacion.
        canalMusica.publicarVideo("Nuevo single", "29/11/2026");
        canalProgramacion.publicarVideo("Curso de Observer", "29/11/2026");

        //Un usuario puede cancelar la suscripcion en cualquier momento.
        canalMusica.cancelarSuscripcion(usuarioCarlos);
        canalMusica.publicarVideo("Concierto en vivo", "30/11/2026");

        System.out.println("Seguidores del canal de musica: " + canalMusica.getCantidadSeguidores());
        System.out.println("Videos recibidos por Omar: " + usuarioOmar.getVideosRecibidos());
        System.out.println("Videos recibidos por Sandra: " + usuarioSandra.getVideosRecibidos());
    }
}
