//Observador concreto: central de emergencias.
public class CentralEmergencias_Ejercicio_05 implements Observador_Humo_Ejercicio_05 {

    @Override
    public void detectarHumo(double concentracion, String ubicacion) {
        System.out.println("[CENTRAL EMERGENCIAS] Alerta de incendio en " + ubicacion
                + " | Concentracion: " + concentracion + " ppm");
    }
}
