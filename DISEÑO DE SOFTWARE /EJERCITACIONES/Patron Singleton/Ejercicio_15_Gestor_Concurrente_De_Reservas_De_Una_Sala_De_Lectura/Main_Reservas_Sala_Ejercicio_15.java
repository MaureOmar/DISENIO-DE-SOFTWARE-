import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

public class Main_Reservas_Sala_Ejercicio_15 {

    private static final int CANTIDAD_SOLICITUDES = 30;

    public static void main(String[] args) throws InterruptedException, ExecutionException {
    System.out.println("=== EJERCICIO 15 | SINGLETON | 15 Gestor Concurrente De Reservas De Una Sala De Lectura ===");
        ExecutorService executor = Executors.newFixedThreadPool(CANTIDAD_SOLICITUDES);
        CountDownLatch listos = new CountDownLatch(CANTIDAD_SOLICITUDES);
        CountDownLatch inicio = new CountDownLatch(1);
        AtomicReference<Gestor_Reservas_Sala_Ejercicio_15> primeraInstancia = new AtomicReference<>();
        List<Future<Boolean>> resultados = new ArrayList<>();

        //Cada tarea representa un puesto que solicita un lugar al mismo tiempo.
        for (int i = 1; i <= CANTIDAD_SOLICITUDES; i++) {
            String identificadorSocio = "SOCIO-" + i;
            resultados.add(executor.submit(() -> {
                Gestor_Reservas_Sala_Ejercicio_15 gestorLocal = Gestor_Reservas_Sala_Ejercicio_15.getInstancia();
                primeraInstancia.compareAndSet(null, gestorLocal);
                listos.countDown();
                inicio.await();
                return gestorLocal.reservar(identificadorSocio);
            }));
        }

        listos.await();
        inicio.countDown();

        int reservasAceptadas = 0;
        for (Future<Boolean> resultado : resultados) {
            if (resultado.get()) {
                reservasAceptadas++;
            }
        }

        executor.shutdown();
        executor.awaitTermination(10, java.util.concurrent.TimeUnit.SECONDS);

        Gestor_Reservas_Sala_Ejercicio_15 gestor = Gestor_Reservas_Sala_Ejercicio_15.getInstancia();
        Set<String> reservas = gestor.obtenerReservasActivas();

        System.out.println("Solicitudes concurrentes realizadas: " + CANTIDAD_SOLICITUDES);
        System.out.println("Reservas aceptadas: " + reservasAceptadas);
        System.out.println("Cantidad de reservas activas: " + reservas.size());
        System.out.println("La instancia Singleton fue unica: "
                + (primeraInstancia.get() == gestor));
        System.out.println("Las reservas activas nunca superan diez: "
                + (reservas.size() <= Gestor_Reservas_Sala_Ejercicio_15.CANTIDAD_LUGARES));
        System.out.println("Lugares disponibles: " + gestor.obtenerLugaresDisponibles());

        String socioReservado = reservas.iterator().next();
        boolean reservaDuplicada = gestor.reservar(socioReservado);
        System.out.println("Reserva duplicada rechazada: " + !reservaDuplicada);

        int lugaresAntes = gestor.obtenerLugaresDisponibles();
        boolean cancelacionInexistente = gestor.cancelar("SOCIO-NO-EXISTENTE");
        System.out.println("Cancelacion inexistente rechazada: " + !cancelacionInexistente);
        System.out.println("La cancelacion no aumento los lugares: "
                + (gestor.obtenerLugaresDisponibles() == lugaresAntes));

        boolean cancelacionValida = gestor.cancelar(socioReservado);
        System.out.println("Reserva cancelada correctamente: " + cancelacionValida);
        System.out.println("Lugar recuperado: " + gestor.obtenerLugaresDisponibles());
    }
}
