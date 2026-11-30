import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main_Observer_Ejercicio_10 {

    public static void main(String[] args) throws InterruptedException {
    System.out.println("=== EJERCICIO 10 | OBSERVER | Sistema Empresarial de Notificación de Riesgos y Cumplimiento Legal ===");
        Registro_Notificaciones_Ejercicio_10 registro = new Registro_Notificaciones_Ejercicio_10();
        Perfil_Riesgo_Cuenta_Ejercicio_10 cuenta = new Perfil_Riesgo_Cuenta_Ejercicio_10(
                "CTA-00123", "Omar Torres", Nivel_Riesgo_Ejercicio_10.BAJO, 20, registro);

        cuenta.registrarObservador(new Cumplimiento_Legal_Ejercicio_10());
        cuenta.registrarObservador(new Prevencion_AML_Ejercicio_10());
        cuenta.registrarObservador(new Reportes_Regulatorios_Ejercicio_10());
        cuenta.registrarObservador(new Observador_Con_Falla_Ejercicio_10());

        //Las notificaciones se ejecutan de forma secuencial y controlada.
        cuenta.modificarRiesgo(Nivel_Riesgo_Ejercicio_10.MEDIO, 45, "Operacion inusual detectada");
        cuenta.modificarRiesgo(Nivel_Riesgo_Ejercicio_10.CRITICO, 95, "Actividad sospechosa repetida");

        //La misma cuenta puede actualizarse desde varios hilos.
        ExecutorService executor = Executors.newFixedThreadPool(4);
        CountDownLatch espera = new CountDownLatch(6);
        for (int i = 0; i < 6; i++) {
            int numero = i;
            executor.submit(() -> {
                try {
                    cuenta.modificarRiesgo(Nivel_Riesgo_Ejercicio_10.ALTO, 60 + numero,
                            "Actualizacion concurrente " + numero);
                } finally {
                    espera.countDown();
                }
            });
        }

        espera.await(10, TimeUnit.SECONDS);
        executor.shutdown();

        System.out.println("Notificaciones exitosas: " + registro.getCantidadExitos());
        System.out.println("Incidencias registradas: " + registro.getCantidadIncidencias());
        System.out.println("Detalle de incidencias: " + registro.getIncidencias());
    }
}
