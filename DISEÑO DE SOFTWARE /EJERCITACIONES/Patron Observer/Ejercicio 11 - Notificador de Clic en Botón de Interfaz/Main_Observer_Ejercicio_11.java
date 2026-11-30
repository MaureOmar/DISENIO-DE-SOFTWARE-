public class Main_Observer_Ejercicio_11 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 11 | OBSERVER | Notificador de Clic en Botón de Interfaz ===");
        Boton_Ejercicio_11 boton = new Boton_Ejercicio_11("Guardar");

        //Cada componente reacciona al clic de forma independiente.
        VentanaPrincipal_Ejercicio_11 ventana = new VentanaPrincipal_Ejercicio_11("Editor de textos");
        Manejador_Contador_Clicks_Ejercicio_11 contador = new Manejador_Contador_Clicks_Ejercicio_11();

        boton.registrarManejador(ventana);
        boton.registrarManejador(contador);

        boton.hacerClic();
        boton.hacerClic();

        //Al quitar el manejador, deja de recibir los clics.
        boton.eliminarManejador(ventana);
        boton.hacerClic();

        System.out.println("Clics registrados por el contador: " + contador.getCantidadClicks());
    }
}
