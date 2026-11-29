//Observador concreto: organismo regulador.
public class Organismo_Regulador_Ejercicio_20 implements Observador_Cuenta_Ejercicio_20 {

    @Override
    public void riesgoActualizado(Perfil_Riesgo_Cuenta_Ejercicio_20 perfilAnterior,
                                  Perfil_Riesgo_Cuenta_Ejercicio_20 perfilActual, String motivo) {
        System.out.println("[REGULADOR] Reporte normativo emitido para "
                + perfilActual.getTitular() + " | Nivel: " + perfilActual.getNivelRiesgo());
    }
}
