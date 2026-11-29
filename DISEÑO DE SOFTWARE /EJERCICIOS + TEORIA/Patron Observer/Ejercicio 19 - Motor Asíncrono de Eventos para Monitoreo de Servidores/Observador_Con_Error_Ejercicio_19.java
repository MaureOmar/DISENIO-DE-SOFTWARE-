//Observador que falla a proposito para demostrar el aislamiento de excepciones.
public class Observador_Con_Error_Ejercicio_19 implements Observador_Servidor_Ejercicio_19 {

    @Override
    public void eventoRecibido(Evento_Servidor_Ejercicio_19 evento) {
        throw new IllegalStateException("No se pudo guardar la metrica del servidor.");
    }
}
