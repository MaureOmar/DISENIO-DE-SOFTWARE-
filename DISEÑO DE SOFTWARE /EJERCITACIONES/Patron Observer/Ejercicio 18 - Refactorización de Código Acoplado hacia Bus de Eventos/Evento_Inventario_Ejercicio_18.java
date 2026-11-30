//Evento que describe un cambio en el stock de un producto.
public class Evento_Inventario_Ejercicio_18 {

    private final Tipo_Evento_Inventario_Ejercicio_18 tipo;
    private final String codigoProducto;
    private final String nombreProducto;
    private final int cantidad;
    private final int stockResultante;
    private final double montoTotal;

    public Evento_Inventario_Ejercicio_18(Tipo_Evento_Inventario_Ejercicio_18 tipo, String codigoProducto,
                                          String nombreProducto, int cantidad, int stockResultante,
                                          double montoTotal) {
        this.tipo = tipo;
        this.codigoProducto = codigoProducto;
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
        this.stockResultante = stockResultante;
        this.montoTotal = montoTotal;
    }

    public Tipo_Evento_Inventario_Ejercicio_18 getTipo() {
        return tipo;
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getStockResultante() {
        return stockResultante;
    }

    public double getMontoTotal() {
        return montoTotal;
    }
}
