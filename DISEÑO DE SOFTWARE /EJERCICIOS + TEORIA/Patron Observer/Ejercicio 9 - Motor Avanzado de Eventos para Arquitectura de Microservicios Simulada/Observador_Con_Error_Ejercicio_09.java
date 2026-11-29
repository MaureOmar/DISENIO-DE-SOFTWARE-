//Observador que falla a proposito para demostrar el aislamiento de excepciones.
public class Observador_Con_Error_Ejercicio_09 implements Observador_Evento_Ejercicio_09 {

    @Override
    public void eventoRecibido(Evento_Ejercicio_09 evento) {
        throw new IllegalStateException("El servicio de auditoria no pudo procesar el evento.");
    }
}
