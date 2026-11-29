//Observador concreto: departamento de reportes regulatorios.
public class Reportes_Regulatorios_Ejercicio_10 implements Observador_Riesgo_Ejercicio_10 {

    @Override
    public void riesgoModificado(Perfil_Riesgo_Cuenta_Ejercicio_10 perfilAnterior,
                                  Perfil_Riesgo_Cuenta_Ejercicio_10 perfilActual, String motivo) {
        System.out.println("[REPORTE REGULATORIO] Reporte generado para la cuenta "
                + perfilActual.getNumeroCuenta() + " | Nivel: " + perfilActual.getNivelRiesgo());
    }
}
