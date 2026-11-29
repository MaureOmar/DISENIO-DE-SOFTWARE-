//Clase auxiliar con los datos y el stock de un producto.
public class Producto_Inventario_Ejercicio_04 {

    private final String codigo;
    private final String nombre;
    private final int umbralStock;
    private int cantidad;

    public Producto_Inventario_Ejercicio_04(String codigo, String nombre, int cantidad, int umbralStock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.umbralStock = umbralStock;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getUmbralStock() {
        return umbralStock;
    }

    public boolean tieneStockBajo() {
        return cantidad < umbralStock;
    }
}
