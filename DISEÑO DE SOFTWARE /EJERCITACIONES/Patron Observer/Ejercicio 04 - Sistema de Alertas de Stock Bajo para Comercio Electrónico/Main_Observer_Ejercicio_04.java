public class Main_Observer_Ejercicio_04 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 04 | OBSERVER | Sistema de Alertas de Stock Bajo para Comercio Electrónico ===");
        Inventario_Ejercicio_04 inventario = new Inventario_Ejercicio_04();

        //Los departamentos se suscriben sin que el inventario los conoce.
        DepartamentoCompras_Ejercicio_04 compras = new DepartamentoCompras_Ejercicio_04();
        DepartamentoMarketing_Ejercicio_04 marketing = new DepartamentoMarketing_Ejercicio_04();

        inventario.registrarObservador(compras);
        inventario.registrarObservador(marketing);

        inventario.agregarProducto(new Producto_Inventario_Ejercicio_04("P001", "Teclado mecanico", 25, 10));
        inventario.agregarProducto(new Producto_Inventario_Ejercicio_04("P002", "Mouse inalambrico", 8, 5));

        //Con stock por encima del umbral no se notifica nada.
        inventario.actualizarStock("P001", 20);
        //Al bajar del umbral se avisa a los dos departamentos.
        inventario.actualizarStock("P001", 4);
        inventario.actualizarStock("P002", 2);

        //Un observador puede dejar de recibir avisos.
        inventario.removerObservador(marketing);
        inventario.actualizarStock("P001", 1);
    }
}
