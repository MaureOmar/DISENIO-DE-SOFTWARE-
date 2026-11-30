//Clase auxiliar con los datos de un producto del inventario.
public class Producto_Inventario_Ejercicio_18 {

    private final String codigo;
    private final String nombre;
    private final double precio;
    private int cantidad;

    public Producto_Inventario_Ejercicio_18(String codigo, String nombre, int cantidad, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
