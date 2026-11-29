//Observador concreto: departamento de cumplimiento legal.
public class Cumplimiento_Legal_Ejercicio_10 implements Observador_Riesgo_Ejercicio_10 {

    @Override
    public void riesgoModificado(Perfil_Riesgo_Cuenta_Ejercicio_10 perfilAnterior,
                                  Perfil_Riesgo_Cuenta_Ejercicio_10 perfilActual, String motivo) {
        System.out.println("[CUMPLIMIENTO LEGAL] Cuenta " + perfilActual.getNumeroCuenta()
                + " | Titular: " + perfilActual.getTitular()
                + " | Riesgo: " + perfilAnterior.getNivelRiesgo() + " -> " + perfilActual.getNivelRiesgo()
                + " | Motivo: " + motivo);
    }
}
