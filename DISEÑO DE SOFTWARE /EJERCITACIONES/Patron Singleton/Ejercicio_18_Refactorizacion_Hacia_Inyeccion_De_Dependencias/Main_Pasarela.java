public class Main_Pasarela {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 18 | SINGLETON | 18 Refactorizacion Hacia Inyeccion De Dependencias ===");
        //El Main obtiene la instancia y se la inyecta a cada consumidor.
        Pasarela_De_Pago pasarela1 = Pasarela_De_Pago.getInstancia();
        Pasarela_De_Pago pasarela2 = Pasarela_De_Pago.getInstancia();

        System.out.println("Ambas llamadas devuelven la misma instancia: " + (pasarela1 == pasarela2));

        Servicio_De_Pedidos servicio = new Servicio_De_Pedidos(pasarela1);
        Reporte_De_Pagos reporte = new Reporte_De_Pagos(pasarela2);

        servicio.confirmarPedido("PED-001", 1500.50);
        servicio.confirmarPedido("PED-002", -100);

        reporte.mostrarCantidadRegistrada();
    }
}
