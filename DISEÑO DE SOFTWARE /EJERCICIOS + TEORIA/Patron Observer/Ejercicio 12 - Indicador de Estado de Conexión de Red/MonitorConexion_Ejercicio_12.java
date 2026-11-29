import java.util.ArrayList;
import java.util.List;

//Sujeto Observable: el monitor avisa cuando cambia el estado de la conexion.
public class MonitorConexion_Ejercicio_12 {

    private final List<Observador_Conexion_Ejercicio_12> observadores = new ArrayList<>();
    private Estado_Conexion_Ejercicio_12 estado = Estado_Conexion_Ejercicio_12.DESCONECTADA;

    //Registra un indicador visual del estado.
    public void registrarObservador(Observador_Conexion_Ejercicio_12 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Indicador registrado: " + observador.getClass().getSimpleName());
        }
    }

    //Elimina un indicador visual.
    public void removerObservador(Observador_Conexion_Ejercicio_12 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Indicador eliminado: " + observador.getClass().getSimpleName());
        }
    }

    //Cambia el estado de la conexion y notifica el cambio.
    public void cambiarEstado(Estado_Conexion_Ejercicio_12 nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("Estado de la conexion: " + nuevoEstado);

        for (Observador_Conexion_Ejercicio_12 observador : observadores) {
            observador.estadoConexionCambiado(estado);
        }
    }

    public Estado_Conexion_Ejercicio_12 getEstado() {
        return estado;
    }
}
