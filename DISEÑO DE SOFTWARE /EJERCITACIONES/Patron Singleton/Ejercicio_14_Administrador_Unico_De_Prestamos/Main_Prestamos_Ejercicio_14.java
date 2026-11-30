import java.time.LocalDate;
import java.util.List;

public class Main_Prestamos_Ejercicio_14 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 14 | SINGLETON | 14 Administrador Unico De Prestamos ===");
        Mostrador_Uno_Ejercicio_14 mostradorUno = new Mostrador_Uno_Ejercicio_14();
        Mostrador_Dos_Ejercicio_14 mostradorDos = new Mostrador_Dos_Ejercicio_14();

        System.out.println("Ambos mostradores utilizan el mismo administrador: "
                + (mostradorUno.obtenerAdministrador() == mostradorDos.obtenerAdministrador()));

        boolean primerPrestamo = mostradorUno.registrarPrestamo("EJ-001", "SOCIO-1", LocalDate.of(2026, 11, 27));
        boolean segundoPrestamo = mostradorDos.registrarPrestamo("EJ-001", "SOCIO-2", LocalDate.of(2026, 11, 27));

        System.out.println("Primer mostrador presta el ejemplar: " + primerPrestamo);
        System.out.println("Segundo mostrador rechaza el mismo ejemplar: " + !segundoPrestamo);

        boolean devolucionInvalida = mostradorDos.registrarDevolucion("EJ-NO-PRESTADO");
        System.out.println("Devolucion sin prestamo activo rechazada: " + !devolucionInvalida);

        boolean devolucionValida = mostradorDos.registrarDevolucion("EJ-001");
        System.out.println("Devolucion registrada: " + devolucionValida);

        boolean nuevoPrestamo = mostradorDos.registrarPrestamo("EJ-001", "SOCIO-2", LocalDate.of(2026, 11, 27));
        System.out.println("El ejemplar vuelve a estar disponible: " + nuevoPrestamo);

        List<Prestamo_Ejercicio_14> prestamosSocio = mostradorUno.obtenerPrestamosActivosDeSocio("SOCIO-2");
        System.out.println("Prestamos activos de SOCIO-2: " + prestamosSocio.size());
    }
}
