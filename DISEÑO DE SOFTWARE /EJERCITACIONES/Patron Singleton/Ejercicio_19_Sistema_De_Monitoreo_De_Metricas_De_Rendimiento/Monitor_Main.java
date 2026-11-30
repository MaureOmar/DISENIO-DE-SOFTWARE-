public class Monitor_Main {

    public static void main(String[] args) throws InterruptedException {
    System.out.println("=== EJERCICIO 19 | SINGLETON | 19 Sistema De Monitoreo De Metricas De Rendimiento ===");
        Colector_De_Metricas colector1 = Colector_De_Metricas.getInstancia();
        Colector_De_Metricas colector2 = Colector_De_Metricas.getInstancia();

        System.out.println("Ambas llamadas devuelven la misma instancia: " + (colector1 == colector2));

        //Cada hilo representa un componente que envia sus propias metricas.
        Thread componenteVentas = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                colector1.registrarContador("Ventas", 1);
                colector1.registrarLatencia("Ventas", 2_000_000L + i * 100_000L);
            }
        });

        Thread componenteConsultas = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                colector1.registrarContador("Consultas", 1);
                colector1.registrarLatencia("Consultas", 5_000_000L + i * 100_000L);
            }
        });

        componenteVentas.start();
        componenteConsultas.start();
        componenteVentas.join();
        componenteConsultas.join();

        colector1.registrarContador("Ventas", 5);

        System.out.println("Resumen consolidado de metricas:");
        System.out.println(colector1.exportarResumen());

        //Probamos el limite de capacidad con metricas adicionales.
        boolean limiteAlcanzado = false;
        for (int i = 1; i <= Colector_De_Metricas.MAXIMO_METRICAS + 5; i++) {
            if (!colector1.registrarContador("Metrica de prueba " + i, 1)) {
                limiteAlcanzado = true;
            }
        }

        System.out.println("Cantidad final de metricas: " + colector1.obtenerCantidadMetricas());
        System.out.println("El limite de memoria fue respetado: " + limiteAlcanzado);
    }
}
