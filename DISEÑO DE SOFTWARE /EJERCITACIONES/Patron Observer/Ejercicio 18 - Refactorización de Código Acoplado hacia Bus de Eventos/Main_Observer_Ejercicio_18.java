public class Main_Observer_Ejercicio_18 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 18 | OBSERVER | Refactorización de Código Acoplado hacia Bus de Eventos ===");
        //El inventario no importa los servicios que reaccionan a sus eventos.
        Inventario_Productos_Ejercicio_18 inventario = new Inventario_Productos_Ejercicio_18();

        Servicio_Facturacion_Ejercicio_18 facturacion = new Servicio_Facturacion_Ejercicio_18();
        Servicio_Estadisticas_Ejercicio_18 estadisticas = new Servicio_Estadisticas_Ejercicio_18();

        inventario.registrarObservador(facturacion);
        inventario.registrarObservador(estadisticas);

        inventario.cargarProducto(new Producto_Inventario_Ejercicio_18("P100", "Auriculares", 20, 45000.0));
        inventario.cargarProducto(new Producto_Inventario_Ejercicio_18("P200", "Mouse", 35, 22000.0));

        inventario.registrarEntrada("P100", 10);
        inventario.registrarSalida("P100", 4);
        inventario.registrarSalida("P200", 12);

        //Un servicio nuevo se agrega sin tocar el inventario.
        inventario.registrarObservador(new Servicio_Estadisticas_Ejercicio_18());
        inventario.registrarSalida("P100", 2);

        //Un servicio puede dejar de recibir eventos.
        inventario.removerObservador(facturacion);
        inventario.registrarSalida("P200", 3);

        System.out.println("Total facturado: $" + facturacion.getFacturado());
        System.out.println("Movimientos del producto P100: " + estadisticas.getMovimientos("P100"));
    }
}
