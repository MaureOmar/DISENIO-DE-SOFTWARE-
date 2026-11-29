//Interfaz Observer para los departamentos que controlan el riesgo de una cuenta.
public interface Observador_Riesgo_Ejercicio_10 {

    void riesgoModificado(Perfil_Riesgo_Cuenta_Ejercicio_10 perfilAnterior,
                           Perfil_Riesgo_Cuenta_Ejercicio_10 perfilActual, String motivo);
}
