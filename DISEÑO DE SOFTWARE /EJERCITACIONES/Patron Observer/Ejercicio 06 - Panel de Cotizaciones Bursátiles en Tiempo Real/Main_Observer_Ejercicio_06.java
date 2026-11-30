import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main_Observer_Ejercicio_06 {

    public static void main(String[] args) throws InterruptedException {
    System.out.println("=== EJERCICIO 06 | OBSERVER | Panel de Cotizaciones Bursátiles en Tiempo Real ===");
        CotizacionAccion_Ejercicio_06 cotizacion = new CotizacionAccion_Ejercicio_06("TECO", 120.0);

        GraficoCotizacion_Ejercicio_06 grafico = new GraficoCotizacion_Ejercicio_06();
        TablaPrecios_Ejercicio_06 tabla = new TablaPrecios_Ejercicio_06();
        AlertaVolatilidad_Ejercicio_06 alerta = new AlertaVolatilidad_Ejercicio_06(3.0);

        cotizacion.registrarObservador(grafico);
        cotizacion.registrarObservador(tabla);
        cotizacion.registrarObservador(alerta);

        cotizacion.actualizarPrecio(126.5);
        cotizacion.actualizarPrecio(118.0);

        //Varios hilos pueden actualizar la cotizacion al mismo tiempo.
        ExecutorService executor = Executors.newFixedThreadPool(4);
        for (int i = 0; i < 8; i++) {
            double precio = 120.0 + (i * 2);
            executor.submit(() -> cotizacion.actualizarPrecio(precio));
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        cotizacion.removerObservador(grafico);
        cotizacion.actualizarPrecio(150.0);

        System.out.println("Precio final de " + cotizacion.getSimbolo() + ": "
                + cotizacion.getPrecioActual());
    }
}
