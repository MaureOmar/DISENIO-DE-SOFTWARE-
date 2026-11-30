//Observador concreto: manejador que cuenta los clics realizados.
public class Manejador_Contador_Clicks_Ejercicio_11 implements Observador_Boton_Ejercicio_11 {

    private int cantidadClicks;

    @Override
    public void botonPresionado(String textoBoton) {
        cantidadClicks++;
        System.out.println("[CONTADOR] Clic numero " + cantidadClicks + " en el boton " + textoBoton);
    }

    public int getCantidadClicks() {
        return cantidadClicks;
    }
}
