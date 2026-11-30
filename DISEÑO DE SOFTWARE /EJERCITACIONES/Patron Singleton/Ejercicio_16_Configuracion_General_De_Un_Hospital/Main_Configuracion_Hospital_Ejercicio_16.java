import java.time.LocalTime;

public class Main_Configuracion_Hospital_Ejercicio_16 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 16 | SINGLETON | 16 Configuracion General De Un Hospital ===");
        //La primera llamada crea la instancia de forma diferida.
        Configuracion_Hospital_Ejercicio_16 configuracion = Configuracion_Hospital_Ejercicio_16.getInstancia();
        Modulo_Recepcion_Ejercicio_16 recepcion = new Modulo_Recepcion_Ejercicio_16();
        Modulo_Consultorios_Ejercicio_16 consultorios = new Modulo_Consultorios_Ejercicio_16();

        boolean mismaInstancia = recepcion.obtenerConfiguracion() == consultorios.obtenerConfiguracion()
                && recepcion.obtenerConfiguracion() == configuracion;
        System.out.println("Las consultas posteriores reutilizan la misma instancia: " + mismaInstancia);

        configuracion.setNombreHospital("Hospital San Juan");
        configuracion.setHorarioApertura(LocalTime.of(7, 30));
        configuracion.setHorarioCierre(LocalTime.of(19, 0));
        configuracion.setDuracionTurnosMinutos(20);

        System.out.println("Recepcion ve: " + recepcion.obtenerNombreHospital()
                + " | " + recepcion.obtenerHorario()
                + " | " + recepcion.obtenerDuracionTurnos() + " minutos");

        System.out.println("Consultorios ven: " + consultorios.obtenerNombreHospital()
                + " | " + consultorios.obtenerHorario()
                + " | " + consultorios.obtenerDuracionTurnos() + " minutos");

        try {
            configuracion.setHorarioCierre(LocalTime.of(6, 0));
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Un cierre anterior a la apertura fue rechazado.");
        }

        try {
            configuracion.setDuracionTurnosMinutos(0);
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Una duracion de cero fue rechazada.");
        }
    }
}
