//Observador concreto: sistema de rociadores automaticos.
public class SistemaRociadores_Ejercicio_05 implements Observador_Humo_Ejercicio_05 {

    private boolean activado;

    @Override
    public void detectarHumo(double concentracion, String ubicacion) {
        activado = true;
        System.out.println("[ROCIADORES] Activando aspersores en " + ubicacion
                + " (concentracion " + concentracion + " ppm)");
    }

    public boolean isActivado() {
        return activado;
    }
}
