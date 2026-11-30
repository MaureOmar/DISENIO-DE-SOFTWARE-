import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main_Observer_Ejercicio_16 {

    public static void main(String[] args) throws InterruptedException {
    System.out.println("=== EJERCICIO 16 | OBSERVER | Panel Financiero de Variación de Divisas ===");
        //El panel administra varias monedas, cada una con su propio sujeto.
        Cotizacion_Divisa_Ejercicio_16 dolar = new Cotizacion_Divisa_Ejercicio_16("USD", 950.0);
        Cotizacion_Divisa_Ejercicio_16 euro = new Cotizacion_Divisa_Ejercicio_16("EUR", 1030.0);

        Grafico_Divisas_Ejercicio_16 grafico = new Grafico_Divisas_Ejercicio_16();
        Tabla_Divisas_Ejercicio_16 tabla = new Tabla_Divisas_Ejercicio_16();
        Alerta_Variacion_Ejercicio_16 alerta = new Alerta_Variacion_Ejercicio_16(2.0);

        dolar.registrarObservador(grafico);
        dolar.registrarObservador(tabla);
        dolar.registrarObservador(alerta);

        euro.registrarObservador(grafico);
        euro.registrarObservador(alerta);

        dolar.actualizarValor(975.0);
        euro.actualizarValor(1015.0);

        //Las cotizaciones pueden llegar desde varios hilos a la vez.
        ExecutorService executor = Executors.newFixedThreadPool(4);
        for (int i = 0; i < 6; i++) {
            double valor = 950.0 + (i * 3);
            executor.submit(() -> dolar.actualizarValor(valor));
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        //Un suscriptor puede dejar de recibir cotizaciones.
        euro.removerObservador(grafico);
        euro.actualizarValor(990.0);

        System.out.println("Dolar final: " + dolar.getValor());
        System.out.println("Euro final: " + euro.getValor());
    }
}
