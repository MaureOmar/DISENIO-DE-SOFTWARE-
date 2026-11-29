//Observador concreto: sistema que guarda el record del juego.
public class Sistema_Recordes_Ejercicio_13 implements Observador_Puntuacion_Ejercicio_13 {

    private int record;

    @Override
    public void puntajeActualizado(int puntosActuales) {
        if (puntosActuales > record) {
            record = puntosActuales;
            System.out.println("[RECORDS] Nuevo record: " + record + " puntos");
        } else {
            System.out.println("[RECORDS] El record sigue siendo: " + record + " puntos");
        }
    }

    public int getRecord() {
        return record;
    }
}
