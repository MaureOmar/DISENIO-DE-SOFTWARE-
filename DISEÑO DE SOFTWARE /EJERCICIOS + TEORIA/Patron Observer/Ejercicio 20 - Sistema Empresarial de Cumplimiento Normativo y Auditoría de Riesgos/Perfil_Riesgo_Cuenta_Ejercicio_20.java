import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;

//Sujeto Observable: el perfil de riesgo de la cuenta notifica a los departamentos.
public class Perfil_Riesgo_Cuenta_Ejercicio_20 {

    private final String titular;
    //Lista segura para trabajar con notificaciones desde varios hilos.
    private final List<Observador_Cuenta_Ejercicio_20> observadores = new CopyOnWriteArrayList<>();
    private final Auditoria_Riesgo_Ejercicio_20 auditoria;
    private Nivel_Riesgo_Cuenta_Ejercicio_20 nivelRiesgo;
    private int puntajeRiesgo;

    public Perfil_Riesgo_Cuenta_Ejercicio_20(String titular, Nivel_Riesgo_Cuenta_Ejercicio_20 nivelRiesgo,
                                             int puntajeRiesgo, Auditoria_Riesgo_Ejercicio_20 auditoria) {
        this.titular = titular;
        this.nivelRiesgo = nivelRiesgo;
        this.puntajeRiesgo = puntajeRiesgo;
        this.auditoria = auditoria;
    }

    //Registra un departamento de cumplimiento.
    public void registrarObservador(Observador_Cuenta_Ejercicio_20 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Departamento registrado en el perfil de " + titular);
        }
    }

    //Elimina un departamento de cumplimiento.
    public void removerObservador(Observador_Cuenta_Ejercicio_20 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Departamento eliminado del perfil de " + titular);
        }
    }

    //Actualiza el riesgo y notifica a cada observador de forma independiente.
    public synchronized void actualizarRiesgo(Nivel_Riesgo_Cuenta_Ejercicio_20 nuevoNivel,
                                               int nuevoPuntaje, String motivo) {
        Perfil_Riesgo_Cuenta_Ejercicio_20 perfilAnterior = crearCopia();

        this.nivelRiesgo = nuevoNivel;
        this.puntajeRiesgo = nuevoPuntaje;

        System.out.println("El perfil de riesgo de " + titular + " paso de "
                + perfilAnterior.getNivelRiesgo() + " a " + nuevoNivel);

        for (Observador_Cuenta_Ejercicio_20 observador : observadores) {
            notificarObservador(observador, perfilAnterior, motivo);
        }
    }

    //Cada observador usa su propio try-catch para que un error no corte el resto.
    private void notificarObservador(Observador_Cuenta_Ejercicio_20 observador,
                                     Perfil_Riesgo_Cuenta_Ejercicio_20 perfilAnterior, String motivo) {
        try {
            observador.riesgoActualizado(perfilAnterior, this, motivo);
            auditoria.registrarNotificacion(observador.getClass().getSimpleName()
                    + " notificado sobre el perfil de " + titular);
        } catch (RuntimeException excepcion) {
            auditoria.registrarIncidencia(observador.getClass().getSimpleName()
                    + " fallo al notificar el perfil de " + titular + ": " + excepcion.getMessage());
            System.out.println("[AUDITORIA] Incidencia registrada: " + excepcion.getMessage());
        }
    }

    //Crea una copia del estado actual para poder compararlo antes del cambio.
    private Perfil_Riesgo_Cuenta_Ejercicio_20 crearCopia() {
        return new Perfil_Riesgo_Cuenta_Ejercicio_20(titular, nivelRiesgo, puntajeRiesgo, auditoria);
    }

    public String getTitular() {
        return titular;
    }

    public Nivel_Riesgo_Cuenta_Ejercicio_20 getNivelRiesgo() {
        return nivelRiesgo;
    }

    public int getPuntajeRiesgo() {
        return puntajeRiesgo;
    }
}
