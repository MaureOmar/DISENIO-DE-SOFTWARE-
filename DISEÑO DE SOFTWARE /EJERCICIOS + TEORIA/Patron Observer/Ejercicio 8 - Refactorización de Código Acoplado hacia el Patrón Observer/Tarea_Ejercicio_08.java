import java.util.ArrayList;
import java.util.List;

//Sujeto Observable: la tarea solo conoce la interfaz de sus observadores.
public class Tarea_Ejercicio_08 {

    private final String titulo;
    private final List<Observador_Tarea_Ejercicio_08> observadores = new ArrayList<>();
    private Estado_Tarea_Ejercicio_08 estado = Estado_Tarea_Ejercicio_08.PENDIENTE;

    public Tarea_Ejercicio_08(String titulo) {
        this.titulo = titulo;
    }

    //Registra un observador sin dependencias con servicios concretos.
    public void registrarObservador(Observador_Tarea_Ejercicio_08 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Observador registrado en la tarea " + titulo);
        }
    }

    //Elimina un observador de la tarea.
    public void removerObservador(Observador_Tarea_Ejercicio_08 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Observador eliminado de la tarea " + titulo);
        }
    }

    //Cambia el estado de la tarea y avisa a todos los observadores.
    public void cambiarEstado(Estado_Tarea_Ejercicio_08 nuevoEstado) {
        Estado_Tarea_Ejercicio_08 estadoAnterior = this.estado;
        this.estado = nuevoEstado;

        System.out.println("La tarea " + titulo + " paso de " + estadoAnterior + " a " + nuevoEstado);

        for (Observador_Tarea_Ejercicio_08 observador : observadores) {
            observador.tareaActualizada(titulo, estadoAnterior, nuevoEstado);
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public Estado_Tarea_Ejercicio_08 getEstado() {
        return estado;
    }
}
