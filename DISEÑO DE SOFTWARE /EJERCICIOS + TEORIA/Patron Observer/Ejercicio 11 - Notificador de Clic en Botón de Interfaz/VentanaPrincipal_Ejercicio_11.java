//Observador concreto: ventana principal de la aplicacion.
public class VentanaPrincipal_Ejercicio_11 implements Observador_Boton_Ejercicio_11 {

    private final String titulo;

    public VentanaPrincipal_Ejercicio_11(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public void botonPresionado(String textoBoton) {
        System.out.println("[VENTANA " + titulo + "] Se ejecuto la accion del boton: " + textoBoton);
    }
}
