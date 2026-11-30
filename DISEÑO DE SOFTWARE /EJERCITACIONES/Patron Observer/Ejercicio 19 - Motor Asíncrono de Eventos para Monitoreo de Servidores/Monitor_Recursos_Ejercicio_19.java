//Observador concreto: monitor que registra los valores de los recursos.
public class Monitor_Recursos_Ejercicio_19 implements Observador_Servidor_Ejercicio_19 {

    @Override
    public void eventoRecibido(Evento_Servidor_Ejercicio_19 evento) {
        System.out.println("[MONITOR] " + evento.getNombreServidor() + " | " + evento.getTipo()
                + ": " + evento.getValor() + "% (umbral " + evento.getUmbral() + "%) | "
                + evento.getDescripcion());
    }
}
