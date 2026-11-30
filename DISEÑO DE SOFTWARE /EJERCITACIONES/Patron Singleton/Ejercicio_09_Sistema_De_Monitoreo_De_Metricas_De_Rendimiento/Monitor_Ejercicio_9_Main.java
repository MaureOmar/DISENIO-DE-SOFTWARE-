public class Monitor_Ejercicio_9_Main {

    public static void main(String[] args) throws InterruptedException {
    System.out.println("=== EJERCICIO 09 | SINGLETON | 09 Sistema De Monitoreo De Metricas De Rendimiento ===");
        Colector_De_Metricas_Ejercicio_9 colector1 = Colector_De_Metricas_Ejercicio_9.getInstancia();
        Colector_De_Metricas_Ejercicio_9 colector2 = Colector_De_Metricas_Ejercicio_9.getInstancia();

        System.out.println("Ambas llamadas devuelven la misma instancia: " + (colector1 == colector2));

        //Cada hilo representa un interceptor o componente distribuido.
        Thread interceptorRed = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                colector1.registrarContador("Peticiones de red", 1);
                colector1.registrarLatencia("Peticiones de red", 3_000_000L + i * 100_000L);
            }
        });

        Thread componenteOperaciones = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                colector1.registrarContador("Operaciones", 1);
                colector1.registrarLatencia("Operaciones", 7_000_000L + i * 100_000L);
            }
        });

        interceptorRed.start();
        componenteOperaciones.start();
        interceptorRed.join();
        componenteOperaciones.join();

        colector1.registrarContador("Operaciones", 5);

        System.out.println("Resumen consolidado de metricas:");
        System.out.println(colector1.exportarResumen());

        //Comprobamos que la capacidad maxima no permite un crecimiento ilimitado.
        boolean limiteAlcanzado = false;
        for (int i = 1; i <= Colector_De_Metricas_Ejercicio_9.MAXIMO_METRICAS + 5; i++) {
            if (!colector1.registrarContador("Metrica de prueba " + i, 1)) {
                limiteAlcanzado = true;
            }
        }

        System.out.println("Cantidad final de metricas: " + colector1.obtenerCantidadMetricas());
        System.out.println("El limite de memoria fue respetado: " + limiteAlcanzado);
    }
}
