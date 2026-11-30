import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main_Observer_Ejercicio_20 {

    public static void main(String[] args) throws InterruptedException {
    System.out.println("=== EJERCICIO 20 | OBSERVER | Sistema Empresarial de Cumplimiento Normativo y Auditoría de Riesgos ===");
        Auditoria_Riesgo_Ejercicio_20 auditoria = new Auditoria_Riesgo_Ejercicio_20();

        Perfil_Riesgo_Cuenta_Ejercicio_20 perfil = new Perfil_Riesgo_Cuenta_Ejercicio_20(
                "Omar Torres", Nivel_Riesgo_Cuenta_Ejercicio_20.BAJO, 15, auditoria);

        Cuenta_Bancaria_Ejercicio_20 cuenta = new Cuenta_Bancaria_Ejercicio_20(
                "CTA-00987", "Cuenta corriente", 250000.0, perfil);

        //Los departamentos no dependen de la clase de la cuenta, solo de la interfaz.
        cuenta.registrarObservador(new Prevencion_AML_Ejercicio_20());
        cuenta.registrarObservador(new Asuntos_Legales_Ejercicio_20());
        cuenta.registrarObservador(new Organismo_Regulador_Ejercicio_20());

        cuenta.registrarMovimiento(-45000.0, "Transferencia al exterior");
        cuenta.actualizarPerfilRiesgo(Nivel_Riesgo_Cuenta_Ejercicio_20.MEDIO, 45,
                "Operacion inusual detectada");
        cuenta.actualizarPerfilRiesgo(Nivel_Riesgo_Cuenta_Ejercicio_20.CRITICO, 95,
                "Patron de movimientos de riesgo");

        //Varios hilos pueden actualizar el perfil al mismo tiempo.
        ExecutorService executor = Executors.newFixedThreadPool(4);
        CountDownLatch espera = new CountDownLatch(8);
        for (int i = 0; i < 8; i++) {
            int numero = i;
            executor.submit(() -> {
                try {
                    cuenta.actualizarPerfilRiesgo(Nivel_Riesgo_Cuenta_Ejercicio_20.ALTO, 60 + numero,
                            "Control concurrente " + numero);
                } finally {
                    espera.countDown();
                }
            });
        }

        espera.await(10, TimeUnit.SECONDS);
        executor.shutdown();

        System.out.println("Notificaciones auditadas: " + auditoria.getCantidadNotificaciones());
        System.out.println("Incidencias auditadas: " + auditoria.getCantidadIncidencias());
        System.out.println("Saldo final de la cuenta " + cuenta.getNumeroCuenta() + ": $" + cuenta.getSaldo());
        System.out.println("Nivel de riesgo final: " + cuenta.getPerfilRiesgo().getNivelRiesgo());
    }
}
