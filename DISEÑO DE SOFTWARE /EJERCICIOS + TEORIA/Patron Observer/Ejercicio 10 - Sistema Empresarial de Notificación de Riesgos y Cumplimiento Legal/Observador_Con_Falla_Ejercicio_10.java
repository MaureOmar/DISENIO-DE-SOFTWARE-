//Observador que falla a proposito para demostrar el aislamiento de incidencias.
public class Observador_Con_Falla_Ejercicio_10 implements Observador_Riesgo_Ejercicio_10 {

    @Override
    public void riesgoModificado(Perfil_Riesgo_Cuenta_Ejercicio_10 perfilAnterior,
                                  Perfil_Riesgo_Cuenta_Ejercicio_10 perfilActual, String motivo) {
        throw new IllegalStateException("El sistema de reportes no pudo generar el reporte.");
    }
}
