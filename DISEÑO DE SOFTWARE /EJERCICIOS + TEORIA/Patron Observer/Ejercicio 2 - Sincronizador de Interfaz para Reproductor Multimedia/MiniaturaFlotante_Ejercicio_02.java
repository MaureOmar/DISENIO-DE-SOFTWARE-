//Observador concreto: miniatura flotante.
public class MiniaturaFlotante_Ejercicio_02 implements Observador_Multimedia_Ejercicio_02 {

    @Override
    public void cancionCambiada(String tituloCancion) {
        System.out.println("[Miniatura flotante] Caratula actualizada para: " + tituloCancion);
    }

    @Override
    public void estadoCambiado(Estado_Reproduccion_Ejercicio_02 estado) {
        System.out.println("[Miniatura flotante] Estado visible: " + estado);
    }
}
