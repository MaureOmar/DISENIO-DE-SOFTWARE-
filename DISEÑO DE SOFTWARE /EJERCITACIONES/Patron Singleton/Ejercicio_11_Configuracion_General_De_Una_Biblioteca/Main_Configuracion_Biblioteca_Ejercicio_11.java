public class Main_Configuracion_Biblioteca_Ejercicio_11 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 11 | SINGLETON | 11 Configuracion General De Una Biblioteca ===");
        Configuracion_Biblioteca_Ejercicio_11 configuracion = Configuracion_Biblioteca_Ejercicio_11.getInstancia();
        Modulo_Prestamos_Ejercicio_11 moduloPrestamos = new Modulo_Prestamos_Ejercicio_11();
        Modulo_Consultas_Ejercicio_11 moduloConsultas = new Modulo_Consultas_Ejercicio_11();

        boolean mismaInstancia = moduloPrestamos.obtenerConfiguracion() == moduloConsultas.obtenerConfiguracion()
                && moduloPrestamos.obtenerConfiguracion() == configuracion;
        System.out.println("Los modulos utilizan la misma configuracion: " + mismaInstancia);

        //La modificacion se realiza una sola vez y ambos modulos observan el cambio.
        configuracion.setNombreBiblioteca("Biblioteca Municipal");
        configuracion.setMaximoLibrosPorSocio(5);
        configuracion.setPlazoDevolucionDias(10);

        System.out.println("Prestamos ve: " + moduloPrestamos.obtenerNombreBiblioteca()
                + " | maximo: " + moduloPrestamos.obtenerMaximoLibrosPorSocio()
                + " | plazo: " + moduloPrestamos.obtenerPlazoDevolucionDias());

        System.out.println("Consultas ve: " + moduloConsultas.obtenerNombreBiblioteca()
                + " | maximo: " + moduloConsultas.obtenerMaximoLibrosPorSocio()
                + " | plazo: " + moduloConsultas.obtenerPlazoDevolucionDias());

        try {
            configuracion.setNombreBiblioteca(" ");
        } catch (IllegalArgumentException excepcion) {
            System.out.println("El nombre vacio fue rechazado correctamente.");
        }

        try {
            configuracion.setMaximoLibrosPorSocio(0);
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Un maximo de cero fue rechazado correctamente.");
        }
    }
}
