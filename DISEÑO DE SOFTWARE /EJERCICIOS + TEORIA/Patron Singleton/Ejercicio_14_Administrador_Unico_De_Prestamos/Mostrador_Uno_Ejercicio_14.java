import java.time.LocalDate;
import java.util.List;

public class Mostrador_Uno_Ejercicio_14 {

    private final Administrador_Prestamos_Ejercicio_14 administrador;

    public Mostrador_Uno_Ejercicio_14() {
        administrador = Administrador_Prestamos_Ejercicio_14.getInstancia();
    }

    public boolean registrarPrestamo(String identificadorEjemplar, String socio, LocalDate fecha) {
        return administrador.registrarPrestamo(identificadorEjemplar, socio, fecha);
    }

    public boolean registrarDevolucion(String identificadorEjemplar) {
        return administrador.registrarDevolucion(identificadorEjemplar);
    }

    public List<Prestamo_Ejercicio_14> obtenerPrestamosActivosDeSocio(String socio) {
        return administrador.obtenerPrestamosActivosDeSocio(socio);
    }

    public Administrador_Prestamos_Ejercicio_14 obtenerAdministrador() {
        return administrador;
    }
}
