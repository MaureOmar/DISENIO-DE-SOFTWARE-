//Observador concreto: personal de conserjeria.
public class Conserjeria_Ejercicio_05 implements Observador_Humo_Ejercicio_05 {

    @Override
    public void detectarHumo(double concentracion, String ubicacion) {
        System.out.println("[CONSERJERIA] Enviando personal a revisar " + ubicacion);
    }
}
