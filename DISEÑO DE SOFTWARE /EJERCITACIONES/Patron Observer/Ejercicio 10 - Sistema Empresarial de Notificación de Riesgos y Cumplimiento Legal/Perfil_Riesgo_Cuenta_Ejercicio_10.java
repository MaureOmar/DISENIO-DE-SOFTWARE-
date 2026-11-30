import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;

//Sujeto Observable: el perfil de riesgo de la cuenta notifica los cambios a los departamentos.
public class Perfil_Riesgo_Cuenta_Ejercicio_10 {

    private final String numeroCuenta;
    private final String titular;
    //Coleccion segura para trabajar con varios hilos a la vez.
    private final List<Observador_Riesgo_Ejercicio_10> observadores = new CopyOnWriteArrayList<>();
    private final Registro_Notificaciones_Ejercicio_10 registro;
    private Nivel_Riesgo_Ejercicio_10 nivelRiesgo;
    private int puntajeRiesgo;

    public Perfil_Riesgo_Cuenta_Ejercicio_10(String numeroCuenta, String titular,
                                             Nivel_Riesgo_Ejercicio_10 nivelRiesgo, int puntajeRiesgo,
                                             Registro_Notificaciones_Ejercicio_10 registro) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.nivelRiesgo = nivelRiesgo;
        this.puntajeRiesgo = puntajeRiesgo;
        this.registro = registro;
    }

    //Registra un departamento interesado en los cambios de riesgo.
    public void registrarObservador(Observador_Riesgo_Ejercicio_10 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Departamento registrado en la cuenta " + numeroCuenta);
        }
    }

    //Elimina un departamento de la lista de observadores.
    public void removerObservador(Observador_Riesgo_Ejercicio_10 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Departamento eliminado de la cuenta " + numeroCuenta);
        }
    }

    //Modifica el perfil de riesgo y notifica de forma secuencial y controlada.
    public synchronized void modificarRiesgo(Nivel_Riesgo_Ejercicio_10 nuevoNivel,
                                              int nuevoPuntaje, String motivo) {
        Perfil_Riesgo_Cuenta_Ejercicio_10 perfilAnterior = crearCopia();

        this.nivelRiesgo = nuevoNivel;
        this.puntajeRiesgo = nuevoPuntaje;

        System.out.println("El riesgo de la cuenta " + numeroCuenta + " paso de "
                + perfilAnterior.getNivelRiesgo() + " a " + nuevoNivel);

        for (Observador_Riesgo_Ejercicio_10 observador : observadores) {
            notificarObservador(observador, perfilAnterior, motivo);
        }
    }

    //Cada observador se ejecuta en un try-catch propio para aislar los errores.
    private void notificarObservador(Observador_Riesgo_Ejercicio_10 observador,
                                     Perfil_Riesgo_Cuenta_Ejercicio_10 perfilAnterior, String motivo) {
        try {
            observador.riesgoModificado(perfilAnterior, this, motivo);
            registro.registrarExito(observador.getClass().getSimpleName()
                    + " notificado correctamente en la cuenta " + numeroCuenta);
        } catch (RuntimeException excepcion) {
            registro.registrarIncidencia(observador.getClass().getSimpleName()
                    + " fallo en la cuenta " + numeroCuenta + ": " + excepcion.getMessage());
            System.out.println("[REGISTRO] Incidencia controlada: " + excepcion.getMessage());
        }
    }

    //Crea una copia del estado actual para poder compararlo antes del cambio.
    private Perfil_Riesgo_Cuenta_Ejercicio_10 crearCopia() {
        return new Perfil_Riesgo_Cuenta_Ejercicio_10(numeroCuenta, titular, nivelRiesgo,
                puntajeRiesgo, registro);
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public Nivel_Riesgo_Ejercicio_10 getNivelRiesgo() {
        return nivelRiesgo;
    }

    public int getPuntajeRiesgo() {
        return puntajeRiesgo;
    }
}
