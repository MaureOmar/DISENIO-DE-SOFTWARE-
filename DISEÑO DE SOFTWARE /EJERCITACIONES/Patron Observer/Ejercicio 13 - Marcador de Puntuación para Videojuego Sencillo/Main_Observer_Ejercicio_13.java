public class Main_Observer_Ejercicio_13 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 13 | OBSERVER | Marcador de Puntuación para Videojuego Sencillo ===");
        MarcadorPuntuacion_Ejercicio_13 marcador = new MarcadorPuntuacion_Ejercicio_13();

        Pantalla_Puntuacion_Ejercicio_13 pantalla = new Pantalla_Puntuacion_Ejercicio_13();
        Sistema_Recordes_Ejercicio_13 recordes = new Sistema_Recordes_Ejercicio_13();

        marcador.registrarObservador(pantalla);
        marcador.registrarObservador(recordes);

        marcador.sumarPuntos(50);
        marcador.sumarPuntos(120);
        marcador.sumarPuntos(30);

        //Un observador puede inscribirse en cualquier momento.
        marcador.registrarObservador(new Pantalla_Puntuacion_Ejercicio_13());
        marcador.sumarPuntos(10);

        //O puede deixar de recibir actualizaciones.
        marcador.removerObservador(pantalla);
        marcador.sumarPuntos(5);

        System.out.println("Puntaje final: " + marcador.getPuntos());
        System.out.println("Record guardado: " + recordes.getRecord());
    }
}
