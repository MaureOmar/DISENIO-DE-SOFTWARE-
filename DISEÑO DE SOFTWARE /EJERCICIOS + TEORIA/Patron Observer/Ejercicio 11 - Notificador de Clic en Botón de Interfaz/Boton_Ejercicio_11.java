import java.util.ArrayList;
import java.util.List;

//Sujeto Observable: el boton avisa a todos los manejadores registrados cuando se presiona.
public class Boton_Ejercicio_11 {

    private final String texto;
    private final List<Observador_Boton_Ejercicio_11> observadores = new ArrayList<>();

    public Boton_Ejercicio_11(String texto) {
        this.texto = texto;
    }

    //Registra un manejador de eventos del boton.
    public void registrarManejador(Observador_Boton_Ejercicio_11 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Manejador registrado en el boton " + texto);
        }
    }

    //Elimina un manejador de eventos del boton.
    public void eliminarManejador(Observador_Boton_Ejercicio_11 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Manejador eliminado del boton " + texto);
        }
    }

    //Simula el clic del usuario y notifica el evento.
    public void hacerClic() {
        System.out.println("Clic en el boton " + texto);
        for (Observador_Boton_Ejercicio_11 observador : observadores) {
            observador.botonPresionado(texto);
        }
    }

    public String getTexto() {
        return texto;
    }
}
