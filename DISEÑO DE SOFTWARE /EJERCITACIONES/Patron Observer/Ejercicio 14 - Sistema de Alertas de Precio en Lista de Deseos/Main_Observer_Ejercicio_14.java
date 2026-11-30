public class Main_Observer_Ejercicio_14 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 14 | OBSERVER | Sistema de Alertas de Precio en Lista de Deseos ===");
        Producto_Ejercicio_14 producto = new Producto_Ejercicio_14("Notebook gamer", 120000.0);

        Notificador_Correo_Ejercicio_14 correo = new Notificador_Correo_Ejercicio_14("omar@correo.com");
        Panel_Web_Ejercicio_14 panel = new Panel_Web_Ejercicio_14();

        producto.registrarObservador(correo);
        producto.registrarObservador(panel);

        //Una bajada de precio genera el aviso con el descuento.
        producto.actualizarPrecio(99000.0);
        //Una subida de precio no genera aviso de descuento.
        producto.actualizarPrecio(105000.0);
        producto.actualizarPrecio(89999.99);

        //Al quitar el panel, deja de actualizarse.
        producto.removerObservador(panel);
        producto.actualizarPrecio(85000.0);

        System.out.println("Precio final: " + producto.getPrecio());
        System.out.println("Productos con descuento mostrados en el panel: "
                + panel.getProductosConDescuento());
    }
}
