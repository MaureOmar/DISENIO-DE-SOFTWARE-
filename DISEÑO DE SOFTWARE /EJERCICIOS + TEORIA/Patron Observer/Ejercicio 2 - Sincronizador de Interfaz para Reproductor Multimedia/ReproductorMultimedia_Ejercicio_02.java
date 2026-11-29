import java.util.ArrayList;
import java.util.List;

//Sujeto Observable: el motor multimedia notifica sus cambios a las vistas.
public class ReproductorMultimedia_Ejercicio_02 {

    private final List<Observador_Multimedia_Ejercicio_02> observadores = new ArrayList<>();
    private String cancionActual = "Sin cancion";
    private Estado_Reproduccion_Ejercicio_02 estado = Estado_Reproduccion_Ejercicio_02.FINALIZADO;

    //Registra un componente visual interested en los cambios.
    public void registrarObservador(Observador_Multimedia_Ejercicio_02 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Componente visual registrado en el reproductor.");
        }
    }

    //Elimina un componente visual de la lista.
    public void removerObservador(Observador_Multimedia_Ejercicio_02 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Componente visual eliminado del reproductor.");
        }
    }

    //Cambia la cancion actual y avisa a todos los observadores.
    public void cargarCancion(String tituloCancion) {
        this.cancionActual = tituloCancion;
        System.out.println("Nueva cancion cargada: " + tituloCancion);
        for (Observador_Multimedia_Ejercicio_02 observador : observadores) {
            observador.cancionCambiada(cancionActual);
        }
    }

    //Inicia la reproduccion.
    public void iniciarReproduccion() {
        cambiarEstado(Estado_Reproduccion_Ejercicio_02.REPRODUCIENDO);
    }

    //Pausa la reproduccion.
    public void pausarReproduccion() {
        cambiarEstado(Estado_Reproduccion_Ejercicio_02.PAUSADO);
    }

    //Finaliza la reproduccion.
    public void finalizarReproduccion() {
        cambiarEstado(Estado_Reproduccion_Ejercicio_02.FINALIZADO);
    }

    //Cambia el estado y notifica el nuevo valor.
    private void cambiarEstado(Estado_Reproduccion_Ejercicio_02 nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("Estado de reproduccion: " + nuevoEstado);
        for (Observador_Multimedia_Ejercicio_02 observador : observadores) {
            observador.estadoCambiado(estado);
        }
    }

    public String getCancionActual() {
        return cancionActual;
    }

    public Estado_Reproduccion_Ejercicio_02 getEstado() {
        return estado;
    }
}
