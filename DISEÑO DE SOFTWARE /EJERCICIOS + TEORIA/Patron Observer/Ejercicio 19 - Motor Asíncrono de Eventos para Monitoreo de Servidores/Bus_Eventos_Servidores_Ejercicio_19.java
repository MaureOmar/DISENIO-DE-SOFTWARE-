import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

//Sujeto Observable: bus centralizado que despacha eventos de forma asincrona.
public class Bus_Eventos_Servidores_Ejercicio_19 {

    //Indice de suscriptores agrupados por categoria de recurso.
    private final Map<Tipo_Recurso_Ejercicio_19, List<Observador_Servidor_Ejercicio_19>> suscriptores =
            new EnumMap<>(Tipo_Recurso_Ejercicio_19.class);

    //Hilo dedicado al despacho asincronico de los eventos.
    private final ExecutorService ejecutor = Executors.newFixedThreadPool(4);

    public Bus_Eventos_Servidores_Ejercicio_19() {
        for (Tipo_Recurso_Ejercicio_19 tipo : Tipo_Recurso_Ejercicio_19.values()) {
            suscriptores.put(tipo, new ArrayList<>());
        }
    }

    //Suscribe un observador a una categoria de recurso.
    public void suscribir(Tipo_Recurso_Ejercicio_19 tipo, Observador_Servidor_Ejercicio_19 observador) {
        if (tipo == null || observador == null) {
            return;
        }

        List<Observador_Servidor_Ejercicio_19> lista = suscriptores.get(tipo);
        if (!lista.contains(observador)) {
            lista.add(observador);
            System.out.println("Observador suscrito a eventos de " + tipo);
        }
    }

    //Cancala la suscripcion de un observador a una categoria.
    public void desuscribir(Tipo_Recurso_Ejercicio_19 tipo, Observador_Servidor_Ejercicio_19 observador) {
        List<Observador_Servidor_Ejercicio_19> lista = suscriptores.get(tipo);
        if (lista != null && lista.remove(observador)) {
            System.out.println("Suscripcion cancelada de eventos de " + tipo);
        }
    }

    //Despacha el evento de forma asincrona a los suscriptores de la categoria.
    public void despachar(Evento_Servidor_Ejercicio_19 evento) {
        System.out.println("Bus despacha evento " + evento.getTipo() + " | "
                + evento.getSeveridad() + " | " + evento.getDescripcion());

        List<Observador_Servidor_Ejercicio_19> lista = suscriptores.get(evento.getTipo());
        for (Observador_Servidor_Ejercicio_19 observador : lista) {
            ejecutor.submit(() -> notificarObservador(observador, evento));
        }
    }

    //Cada observador se ejecuta en su propia tarea y los errores quedan aislados.
    private void notificarObservador(Observador_Servidor_Ejercicio_19 observador,
                                     Evento_Servidor_Ejercicio_19 evento) {
        try {
            observador.eventoRecibido(evento);
        } catch (RuntimeException excepcion) {
            System.out.println("[BUS] Error aislado en " + observador.getClass().getSimpleName()
                    + ": " + excepcion.getMessage());
        }
    }

    //Cierra el bus esperando el procesamiento de los eventos pendientes.
    public void cerrar() throws InterruptedException {
        ejecutor.shutdown();
        ejecutor.awaitTermination(5, TimeUnit.SECONDS);
    }

    public int getCantidadSuscriptores(Tipo_Recurso_Ejercicio_19 tipo) {
        return suscriptores.get(tipo).size();
    }
}
