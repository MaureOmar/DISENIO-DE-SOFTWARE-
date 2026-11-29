//Observador concreto: barra de reproduccion inferior.
public class BarraReproduccion_Ejercicio_02 implements Observador_Multimedia_Ejercicio_02 {

    @Override
    public void cancionCambiada(String tituloCancion) {
        System.out.println("[Barra inferior] Mostrando cancion: " + tituloCancion);
    }

    @Override
    public void estadoCambiado(Estado_Reproduccion_Ejercicio_02 estado) {
        System.out.println("[Barra inferior] Boton actualizado para el estado: " + estado);
    }
}
