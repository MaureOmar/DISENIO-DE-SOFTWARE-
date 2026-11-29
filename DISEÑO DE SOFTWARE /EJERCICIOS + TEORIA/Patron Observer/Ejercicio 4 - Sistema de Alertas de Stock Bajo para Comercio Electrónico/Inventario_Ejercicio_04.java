import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//Sujeto Observable: el inventario avisa cuando un producto queda por debajo del umbral.
public class Inventario_Ejercicio_04 {

    private final Map<String, Producto_Inventario_Ejercicio_04> productos = new HashMap<>();
    private final List<Observador_Inventario_Ejercicio_04> observadores = new ArrayList<>();

    //Agrega un producto al inventario.
    public void agregarProducto(Producto_Inventario_Ejercicio_04 producto) {
        productos.put(producto.getCodigo(), producto);
        System.out.println("Producto cargado: " + producto.getNombre());
    }

    //Registra un observador nuevo sin modificar esta clase.
    public void registrarObservador(Observador_Inventario_Ejercicio_04 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Observador registrado: " + observador.getClass().getSimpleName());
        }
    }

    //Elimina un observador del inventario.
    public void removerObservador(Observador_Inventario_Ejercicio_04 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Observador eliminado: " + observador.getClass().getSimpleName());
        }
    }

    //Actualiza el stock y notifica solo si el stock quedo por debajo del umbral.
    public void actualizarStock(String codigoProducto, int nuevaCantidad) {
        Producto_Inventario_Ejercicio_04 producto = productos.get(codigoProducto);

        if (producto == null) {
            System.out.println("El producto " + codigoProducto + " no existe en el inventario.");
            return;
        }

        producto.setCantidad(nuevaCantidad);
        System.out.println("Stock actualizado de " + producto.getNombre() + ": " + nuevaCantidad);

        if (producto.tieneStockBajo()) {
            notificarStockBajo(producto);
        }
    }

    //Notifica el evento a todos los observadores registrados.
    private void notificarStockBajo(Producto_Inventario_Ejercicio_04 producto) {
        for (Observador_Inventario_Ejercicio_04 observador : observadores) {
            observador.stockBajo(producto, producto.getCantidad(), producto.getUmbralStock());
        }
    }

    public Producto_Inventario_Ejercicio_04 getProducto(String codigoProducto) {
        return productos.get(codigoProducto);
    }
}
