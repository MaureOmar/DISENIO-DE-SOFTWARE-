import java.time.Instant;
import java.util.List;

public class Auditoria_Ejercicio_10_Main {

    public static void main(String[] args) throws InterruptedException {
    System.out.println("=== EJERCICIO 10 | SINGLETON | 10 Contenedor De Estado Global Y Auditoria De Seguridad ===");
        Auditor_Seguridad_Ejercicio_10 auditor1 = Auditor_Seguridad_Ejercicio_10.getInstancia();
        Auditor_Seguridad_Ejercicio_10 auditor2 = Auditor_Seguridad_Ejercicio_10.getInstancia();

        System.out.println("Ambas llamadas devuelven la misma instancia: " + (auditor1 == auditor2));

        //Varios operadores pueden registrar acciones criticas simultaneamente.
        Thread operadorUno = new Thread(() -> {
            auditor1.registrarEvento("SESION-001", "TRANSFERENCIA", "Transferencia bancaria");
            auditor1.registrarEvento("SESION-001", "PRIVILEGIO", "Cambio de permisos");
            auditor1.registrarEvento("SESION-001", "SALIDA", "Cierre de sesion");
        });

        Thread operadorDos = new Thread(() -> {
            auditor1.registrarEvento("SESION-002", "TRANSFERENCIA", "Transferencia entre cuentas");
            auditor1.registrarEvento("SESION-002", "MODIFICACION", "Actualizacion de privilegios");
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

        List<Registro_Seguridad_Ejercicio_10> traza = auditor1.obtenerTrazaCompleta();
        boolean ordenCorrecto = true;

        for (int i = 1; i < traza.size(); i++) {
            Registro_Seguridad_Ejercicio_10 anterior = traza.get(i - 1);
            Registro_Seguridad_Ejercicio_10 actual = traza.get(i);

            if (actual.getNumeroSecuencia() <= anterior.getNumeroSecuencia()
                    || !actual.getMarcaTiempo().isAfter(anterior.getMarcaTiempo())) {
                ordenCorrecto = false;
            }
        }

        System.out.println("La traza conserva el orden cronologico: " + ordenCorrecto);

        try {
            traza.add(new Registro_Seguridad_Ejercicio_10(
                    99, "SESION-PRUEBA", Instant.now(), "PRUEBA", "No permitido"));
            System.out.println("Error: la traza no deberia permitir modificaciones.");
        } catch (UnsupportedOperationException excepcion) {
            System.out.println("La traza no puede modificarse desde fuera.");
        }

        System.out.println("Traza completa de seguridad:");
        System.out.println(auditor1.exportarTraza());
    }
}
