//Observador concreto: sistema de alertas por severidad.
public class Alerta_Severidad_Ejercicio_19 implements Observador_Servidor_Ejercicio_19 {

    @Override
    public void eventoRecibido(Evento_Servidor_Ejercicio_19 evento) {
        if (evento.getSeveridad() == Severidad_Evento_Ejercicio_19.CRITICO) {
            System.out.println("[ALERTA CRITICA] " + evento.getNombreServidor() + " | "
                    + evento.getTipo() + " en " + evento.getValor() + "% | " + evento.getDescripcion());
        } else if (evento.getSeveridad() == Severidad_Evento_Ejercicio_19.ADVERTENCIA) {
            System.out.println("[ALERTA] " + evento.getNombreServidor() + " | " + evento.getTipo()
                    + " en " + evento.getValor() + "%");
        }
    }
}
