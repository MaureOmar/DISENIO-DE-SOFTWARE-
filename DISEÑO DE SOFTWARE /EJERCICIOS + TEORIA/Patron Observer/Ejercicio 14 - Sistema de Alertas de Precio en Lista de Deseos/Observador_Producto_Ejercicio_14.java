//Interfaz Observer que recibe las variaciones de precio de un producto.
public interface Observador_Producto_Ejercicio_14 {

    void precioActualizado(String nombreProducto, double precioAnterior, double precioNuevo,
                           double porcentajeDescuento);
}
