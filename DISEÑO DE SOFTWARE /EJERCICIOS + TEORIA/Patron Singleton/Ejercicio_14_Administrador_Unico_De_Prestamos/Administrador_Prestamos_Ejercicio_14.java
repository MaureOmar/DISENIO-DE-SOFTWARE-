import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Administrador_Prestamos_Ejercicio_14 {

    private static final Administrador_Prestamos_Ejercicio_14 Instancia = new Administrador_Prestamos_Ejercicio_14();

    //Cada identificador representa un ejemplar fisico aunque pertenezca al mismo titulo.
    private final Map<String, Prestamo_Ejercicio_14> prestamosActivos = new HashMap<>();

    private Administrador_Prestamos_Ejercicio_14() {
    }

    public static Administrador_Prestamos_Ejercicio_14 getInstancia() {
        return Instancia;
    }

    public boolean registrarPrestamo(String identificadorEjemplar, String socio, LocalDate fecha) {
        if (identificadorEjemplar == null || identificadorEjemplar.isBlank()
                || socio == null || socio.isBlank() || fecha == null) {
            return false;
        }

        //No se permite prestar dos veces el mismo ejemplar fisico.
        if (prestamosActivos.containsKey(identificadorEjemplar)) {
            return false;
        }

        prestamosActivos.put(identificadorEjemplar,
                new Prestamo_Ejercicio_14(identificadorEjemplar, socio, fecha));
        return true;
    }

    public boolean registrarDevolucion(String identificadorEjemplar) {
        if (identificadorEjemplar == null || identificadorEjemplar.isBlank()) {
            return false;
        }

        //remove devuelve null cuando no existe un prestamo activo.
        return prestamosActivos.remove(identificadorEjemplar) != null;
    }

    public List<Prestamo_Ejercicio_14> obtenerPrestamosActivosDeSocio(String socio) {
        List<Prestamo_Ejercicio_14> resultado = new ArrayList<>();

        for (Prestamo_Ejercicio_14 prestamo : prestamosActivos.values()) {
            if (prestamo.getSocio().equalsIgnoreCase(socio)) {
                resultado.add(prestamo);
            }
        }

        return List.copyOf(resultado);
    }

    public int obtenerCantidadPrestamosActivos() {
        return prestamosActivos.size();
    }
}
