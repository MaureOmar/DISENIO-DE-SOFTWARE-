import java.util.HashSet;
import java.util.Set;

public class Gestor_Reservas_Sala_Ejercicio_15 {

    public static final int CANTIDAD_LUGARES = 10;

    //volatile permite comprobar de forma segura la instancia dentro del patron de doble verificacion.
    private static volatile Gestor_Reservas_Sala_Ejercicio_15 instancia;

    private final Set<String> reservasActivas = new HashSet<>();

    private Gestor_Reservas_Sala_Ejercicio_15() {
    }

    public static Gestor_Reservas_Sala_Ejercicio_15 getInstancia() {
        //La doble verificacion y el bloqueo evitan crear dos instancias en paralelo.
        if (instancia == null) {
            synchronized (Gestor_Reservas_Sala_Ejercicio_15.class) {
                if (instancia == null) {
                    instancia = new Gestor_Reservas_Sala_Ejercicio_15();
                }
            }
        }

        return instancia;
    }

    //La sincronizacion vuelve atomica la comprobacion y el registro de la reserva.
    public synchronized boolean reservar(String identificadorSocio) {
        if (identificadorSocio == null || identificadorSocio.isBlank()) {
            return false;
        }

        if (reservasActivas.contains(identificadorSocio)) {
            return false;
        }

        if (reservasActivas.size() >= CANTIDAD_LUGARES) {
            return false;
        }

        reservasActivas.add(identificadorSocio);
        return true;
    }

    public synchronized boolean cancelar(String identificadorSocio) {
        //Cancelar una reserva inexistente no libera un lugar adicionales.
        return reservasActivas.remove(identificadorSocio);
    }

    public synchronized int obtenerLugaresDisponibles() {
        return CANTIDAD_LUGARES - reservasActivas.size();
    }

    public synchronized Set<String> obtenerReservasActivas() {
        return Set.copyOf(reservasActivas);
    }
}
