import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

//Sujeto Observable: bus centralizado de eventos con indices por tipo y envio asincronico.
public class Bus_Eventos_Ejercicio_09 {

    //Indice de suscriptores agrupados por tipo de evento.
    private final Map<Tipo_Evento_Ejercicio_09, List<Observador_Evento_Ejercicio_09>> suscriptores =
            new EnumMap<>(Tipo_Evento_Ejercicio_09.class);

    //Hilo separado para procesar las notificaciones de forma asincrona.
    private final ExecutorService ejecutor = Executors.newFixedThreadPool(3);

    public Bus_Eventos_Ejercicio_09() {
        for (Tipo_Evento_Ejercicio_09 tipo : Tipo_Evento_Ejercicio_09.values()) {
            suscriptores.put(tipo, new ArrayList<>());
        }
    }

    //Suscribe un observador a un tipo de evento.
    public void suscribir(Tipo_Evento_Ejercicio_09 tipo, Observador_Evento_Ejercicio_09 observador) {
        if (tipo == null || observador == null) {
            return;
        }

        List<Observador_Evento_Ejercicio_09> lista = suscriptores.get(tipo);
        if (!lista.contains(observador)) {
            lista.add(observador);
            System.out.println("Servicio suscrito al evento " + tipo);
        }
    }

    //Cancela la suscripcion de un observador a un tipo de evento.
    public void desuscribir(Tipo_Evento_Ejercicio_09 tipo, Observador_Evento_Ejercicio_09 observador) {
        List<Observador_Evento_Ejercicio_09> lista = suscriptores.get(tipo);
        if (lista != null && lista.remove(observador)) {
            System.out.println("Suscripcion cancelada del evento " + tipo);
        }
    }

    //Publica el evento y entrega la notificacion de forma asincrona.
    public void publicar(Evento_Ejercicio_09 evento) {
        System.out.println("Bus publica el evento " + evento.getTipo() + ": " + evento.getDescripcion());

        List<Observador_Evento_Ejercicio_09> lista = suscriptores.get(evento.getTipo());
        for (Observador_Evento_Ejercicio_09 observador : lista) {
            ejecutor.submit(() -> notificarObservador(observador, evento));
        }
    }

    //Cada observador se ejecuta en su propia tarea y los errores quedan aislados.
    private void notificarObservador(Observador_Evento_Ejercicio_09 observador, Evento_Ejercicio_09 evento) {
        try {
            observador.eventoRecibido(evento);
        } catch (RuntimeException excepcion) {
            System.out.println("[BUS] Error aislado en el observador "
                    + observador.getClass().getSimpleName() + ": " + excepcion.getMessage());
        }
    }

    //Cierra el bus esperando el procesamiento de los eventos pendientes.
    public void cerrar() throws InterruptedException {
        ejecutor.shutdown();
        ejecutor.awaitTermination(5, TimeUnit.SECONDS);
    }

    public int getCantidadSuscriptores(Tipo_Evento_Ejercicio_09 tipo) {
        return suscriptores.get(tipo).size();
    }
}
