import java.time.Instant;
import java.util.List;

public class Auditoria_Main {

    public static void main(String[] args) throws InterruptedException {
    System.out.println("=== EJERCICIO 20 | SINGLETON | 20 Contenedor De Estado Global Y Auditoria De Seguridad ===");
        Auditor_Seguridad auditor1 = Auditor_Seguridad.getInstancia();
        Auditor_Seguridad auditor2 = Auditor_Seguridad.getInstancia();

        System.out.println("Ambas llamadas devuelven la misma instancia: " + (auditor1 == auditor2));

        //Varios operadores pueden registrar eventos al mismo tiempo.
        Thread operadorUno = new Thread(() -> {
            auditor1.registrarEvento("SESION-001", "ACCESO", "Ingreso al sistema");
            auditor1.registrarEvento("SESION-001", "CONSULTA", "Consulta del expediente 10");
            auditor1.registrarEvento("SESION-001", "SALIDA", "Cierre de sesion");
        });

        Thread operadorDos = new Thread(() -> {
            auditor1.registrarEvento("SESION-002", "ACCESO", "Ingreso al sistema");
            auditor1.registrarEvento("SESION-002", "MODIFICACION", "Actualizacion del usuario 5");
            auditor1.registrarEvento("SESION-002", "SALIDA", "Cierre de sesion");
        });

        operadorUno.start();
        operadorDos.start();
        operadorUno.join();
        operadorDos.join();

        int cantidadEsperada = 6;
        int cantidadObtenida = auditor1.obtenerCantidadRegistros();
        System.out.println("Cantidad de registros: " + cantidadObtenida);
        System.out.println("Se registraron todos los eventos: " + (cantidadEsperada == cantidadObtenida));

        List<Registro_Seguridad> traza = auditor1.obtenerTrazaCompleta();
        boolean ordenCorrecto = true;

        for (int i = 1; i < traza.size(); i++) {
            if (!traza.get(i).getMarcaTiempo().isAfter(traza.get(i - 1).getMarcaTiempo())) {
                ordenCorrecto = false;
            }
        }

        System.out.println("La traza conserva el orden cronologico: " + ordenCorrecto);

        try {
            traza.add(new Registro_Seguridad("SESION-PRUEBA", Instant.now(), "PRUEBA", "No permitido"));
            System.out.println("Error: la traza no deberia permitir modificaciones.");
        } catch (UnsupportedOperationException excepcion) {
            System.out.println("La traza no puede modificarse desde fuera.");
        }

        System.out.println("Traza completa de seguridad:");
        System.out.println(auditor1.exportarTraza());
    }
}
