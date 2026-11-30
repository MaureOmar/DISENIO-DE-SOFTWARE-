//Observador concreto: departamento de prevencion de lavado de dinero (AML).
public class Prevencion_AML_Ejercicio_10 implements Observador_Riesgo_Ejercicio_10 {

    @Override
    public void riesgoModificado(Perfil_Riesgo_Cuenta_Ejercicio_10 perfilAnterior,
                                  Perfil_Riesgo_Cuenta_Ejercicio_10 perfilActual, String motivo) {
        if (perfilActual.getNivelRiesgo() == Nivel_Riesgo_Ejercicio_10.CRITICO
                || perfilActual.getNivelRiesgo() == Nivel_Riesgo_Ejercicio_10.ALTO) {
            System.out.println("[AML] Revision reforzada para la cuenta " + perfilActual.getNumeroCuenta()
                    + " | Puntaje: " + perfilActual.getPuntajeRiesgo());
        } else {
            System.out.println("[AML] Monitoreo estandar para la cuenta " + perfilActual.getNumeroCuenta());
        }
    }
}
