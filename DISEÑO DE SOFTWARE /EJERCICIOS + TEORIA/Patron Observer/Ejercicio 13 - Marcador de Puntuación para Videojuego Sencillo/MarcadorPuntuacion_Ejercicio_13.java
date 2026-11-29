import java.util.ArrayList;
import java.util.List;

//Sujeto Observable: el marcador de puntuacion avisa cada vez que cambia el puntaje.
public class MarcadorPuntuacion_Ejercicio_13 {

    private final List<Observador_Puntuacion_Ejercicio_13> observadores = new ArrayList<>();
    private int puntos;

    //Registra un observador del puntaje de forma dinamica.
    public void registrarObservador(Observador_Puntuacion_Ejercicio_13 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Observador registrado en el marcador.");
        }
    }

    //Elimina un observador del marcador.
    public void removerObservador(Observador_Puntuacion_Ejercicio_13 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Observador eliminado del marcador.");
        }
    }

    //Suma puntos y notifica el nuevo valor.
    public void sumarPuntos(int cantidad) {
        if (cantidad <= 0) {
            return;
        }

        this.puntos += cantidad;
        System.out.println("El jugador obtuvo " + cantidad + " puntos. Total: " + puntos);

        for (Observador_Puntuacion_Ejercicio_13 observador : observadores) {
            observador.puntajeActualizado(puntos);
        }
    }

    public int getPuntos() {
        return puntos;
    }
}
