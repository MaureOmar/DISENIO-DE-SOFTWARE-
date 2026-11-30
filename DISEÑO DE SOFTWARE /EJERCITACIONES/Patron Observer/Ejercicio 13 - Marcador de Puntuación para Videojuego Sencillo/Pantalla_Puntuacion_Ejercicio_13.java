//Observador concreto: pantalla que muestra el puntaje actual.
public class Pantalla_Puntuacion_Ejercicio_13 implements Observador_Puntuacion_Ejercicio_13 {

    @Override
    public void puntajeActualizado(int puntosActuales) {
        System.out.println("[PANTALLA] Puntos: " + puntosActuales);
    }
}
