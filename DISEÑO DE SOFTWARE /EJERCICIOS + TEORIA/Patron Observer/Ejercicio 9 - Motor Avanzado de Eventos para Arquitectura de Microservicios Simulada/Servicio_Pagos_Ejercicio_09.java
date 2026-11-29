//Observador concreto: microservicio de pagos.
public class Servicio_Pagos_Ejercicio_09 implements Observador_Evento_Ejercicio_09 {

    @Override
    public void eventoRecibido(Evento_Ejercicio_09 evento) {
        System.out.println("[SERVICIO PAGOS] Procesando pago | Monto: "
                + evento.getDatos().get("monto") + " | Metodo: " + evento.getDatos().get("metodo"));
    }
}
