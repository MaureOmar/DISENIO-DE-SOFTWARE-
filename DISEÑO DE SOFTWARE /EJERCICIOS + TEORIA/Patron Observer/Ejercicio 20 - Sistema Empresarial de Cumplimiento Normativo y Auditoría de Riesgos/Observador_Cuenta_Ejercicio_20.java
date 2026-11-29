//Interfaz Observer para los departamentos de cumplimiento de la cuenta.
public interface Observador_Cuenta_Ejercicio_20 {

    void riesgoActualizado(Perfil_Riesgo_Cuenta_Ejercicio_20 perfilAnterior,
                            Perfil_Riesgo_Cuenta_Ejercicio_20 perfilActual, String motivo);
}
