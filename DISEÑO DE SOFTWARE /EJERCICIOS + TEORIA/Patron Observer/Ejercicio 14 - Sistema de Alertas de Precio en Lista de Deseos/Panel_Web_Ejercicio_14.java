//Observador concreto: panel web de la lista de deseos.
public class Panel_Web_Ejercicio_14 implements Observador_Producto_Ejercicio_14 {

    private int productosConDescuento;

    @Override
    public void precioActualizado(String nombreProducto, double precioAnterior, double precioNuevo,
                                  double porcentajeDescuento) {
        productosConDescuento++;
        System.out.println("[PANEL WEB] " + nombreProducto + " | Precio anterior: " + precioAnterior
                + " | Precio actual: " + precioNuevo);
    }

    public int getProductosConDescuento() {
        return productosConDescuento;
    }
}
