//Observador concreto: widget del escritorio.
public class WidgetEscritorio_Ejercicio_02 implements Observador_Multimedia_Ejercicio_02 {

    @Override
    public void cancionCambiada(String tituloCancion) {
        System.out.println("[Widget de escritorio] Cancion: " + tituloCancion);
    }

    @Override
    public void estadoCambiado(Estado_Reproduccion_Ejercicio_02 estado) {
        System.out.println("[Widget de escritorio] Reproduccion: " + estado);
    }
}
