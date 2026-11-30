//Observador concreto: departamento de prevencion de lavado de dinero (AML).
public class Prevencion_AML_Ejercicio_20 implements Observador_Cuenta_Ejercicio_20 {

    @Override
    public void riesgoActualizado(Perfil_Riesgo_Cuenta_Ejercicio_20 perfilAnterior,
                                  Perfil_Riesgo_Cuenta_Ejercicio_20 perfilActual, String motivo) {
        if (perfilActual.getNivelRiesgo() == Nivel_Riesgo_Cuenta_Ejercicio_20.CRITICO) {
            System.out.println("[AML] Bloqueo preventivo y reporte al regulator para "
                    + perfilActual.getTitular() + " | Motivo: " + motivo);
        } else {
            System.out.println("[AML] Monitoreo reforzado para " + perfilActual.getTitular()
                    + " | Puntaje: " + perfilActual.getPuntajeRiesgo());
        }
    }
}
