//Observador concreto: departamento de asuntos legales.
public class Asuntos_Legales_Ejercicio_20 implements Observador_Cuenta_Ejercicio_20 {

    @Override
    public void riesgoActualizado(Perfil_Riesgo_Cuenta_Ejercicio_20 perfilAnterior,
                                  Perfil_Riesgo_Cuenta_Ejercicio_20 perfilActual, String motivo) {
        System.out.println("[LEGAL] Constancia registrada para " + perfilActual.getTitular()
                + " | Riesgo: " + perfilAnterior.getNivelRiesgo() + " -> "
                + perfilActual.getNivelRiesgo());
    }
}
