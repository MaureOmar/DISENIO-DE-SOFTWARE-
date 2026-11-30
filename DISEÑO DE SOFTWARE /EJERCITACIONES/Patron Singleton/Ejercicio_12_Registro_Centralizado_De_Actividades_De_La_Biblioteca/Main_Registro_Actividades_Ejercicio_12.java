import java.util.List;

public class Main_Registro_Actividades_Ejercicio_12 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 12 | SINGLETON | 12 Registro Centralizado De Actividades De La Biblioteca ===");
        Sector_Prestamos_Ejercicio_12 prestamos = new Sector_Prestamos_Ejercicio_12();
        Sector_Devoluciones_Ejercicio_12 devoluciones = new Sector_Devoluciones_Ejercicio_12();
        Sector_Atencion_Socios_Ejercicio_12 atencion = new Sector_Atencion_Socios_Ejercicio_12();

        boolean mismoRegistro = prestamos.obtenerRegistro() == devoluciones.obtenerRegistro()
                && devoluciones.obtenerRegistro() == atencion.obtenerRegistro();
        System.out.println("Los tres sectores utilizan el mismo registro: " + mismoRegistro);

        prestamos.registrarActividad("Prestamo del libro Harry Potter");
        devoluciones.registrarActividad("Devolucion del libro El Hobbit");
        atencion.registrarActividad("Consulta de disponibilidad de un socio");

        Registro_Actividades_Biblioteca_Ejercicio_12 registro = Registro_Actividades_Biblioteca_Ejercicio_12.getInstancia();
        System.out.println("Cantidad total de eventos: " + registro.obtenerCantidadEventos());

        List<Actividad_Biblioteca_Ejercicio_12> historial = registro.obtenerHistorialCompleto();
        System.out.println("Historial completo de actividades:");
        for (Actividad_Biblioteca_Ejercicio_12 actividad : historial) {
            System.out.println(actividad.getFecha() + " " + actividad.getHora()
                    + " | " + actividad.getSector() + " | " + actividad.getDescripcion());
        }

        System.out.println("Ultimo evento del historial: " + historial.get(historial.size() - 1).getDescripcion());

        List<Actividad_Biblioteca_Ejercicio_12> prestamosFiltrados = registro.filtrarPorSector("Prestamos");
        System.out.println("Eventos del sector Prestamos: " + prestamosFiltrados.size());

        try {
            historial.clear();
            System.out.println("Error: el historial no deberia poder modificarse.");
        } catch (UnsupportedOperationException excepcion) {
            System.out.println("El historial no puede modificarse desde fuera.");
        }
    }
}
