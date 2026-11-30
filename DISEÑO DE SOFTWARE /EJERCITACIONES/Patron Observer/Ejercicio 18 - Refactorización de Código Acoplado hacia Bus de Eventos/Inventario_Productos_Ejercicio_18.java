import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//Sujeto Observable: el inventario publica eventos y no conoce a los servicios concretos.
public class Inventario_Productos_Ejercicio_18 {

    private final Map<String, Producto_Inventario_Ejercicio_18> productos = new HashMap<>();
    private final List<Observador_Inventario_Ejercicio_18> observadores = new ArrayList<>();

    //Carga un producto en el inventario.
    public void cargarProducto(Producto_Inventario_Ejercicio_18 producto) {
        productos.put(producto.getCodigo(), producto);
        System.out.println("Producto cargado: " + producto.getNombre());
    }

    //Registra un observador del bus de eventos del inventario.
    public void registrarObservador(Observador_Inventario_Ejercicio_18 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Observador registrado: " + observador.getClass().getSimpleName());
        }
    }

    //Elimina un observador del bus de eventos.
    public void removerObservador(Observador_Inventario_Ejercicio_18 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Observador eliminado: " + observador.getClass().getSimpleName());
        }
    }

    //Registra el ingreso de stock y publica el evento.
    public void registrarEntrada(String codigoProducto, int cantidad) {
        Producto_Inventario_Ejercicio_18 producto = productos.get(codigoProducto);

        if (producto == null) {
            System.out.println("El producto " + codigoProducto + " no existe en el inventario.");
            return;
        }

        producto.setCantidad(producto.getCantidad() + cantidad);
        System.out.println("Entrada de " + cantidad + " unidades de " + producto.getNombre());

        publicarEvento(new Evento_Inventario_Ejercicio_18(Tipo_Evento_Inventario_Ejercicio_18.ENTRADA_STOCK,
                producto.getCodigo(), producto.getNombre(), cantidad, producto.getCantidad(), 0.0));
    }

    //Registra la salida de stock y publica el evento.
    public void registrarSalida(String codigoProducto, int cantidad) {
        Producto_Inventario_Ejercicio_18 producto = productos.get(codigoProducto);

        if (producto == null) {
            System.out.println("El producto " + codigoProducto + " no existe en el inventario.");
            return;
        }

        producto.setCantidad(producto.getCantidad() - cantidad);
        System.out.println("Salida de " + cantidad + " unidades de " + producto.getNombre());

        publicarEvento(new Evento_Inventario_Ejercicio_18(Tipo_Evento_Inventario_Ejercicio_18.SALIDA_STOCK,
                producto.getCodigo(), producto.getNombre(), cantidad, producto.getCantidad(),
                cantidad * producto.getPrecio()));
    }

    //Notifica el evento a todos los observadores registrados.
    private void publicarEvento(Evento_Inventario_Ejercicio_18 evento) {
        for (Observador_Inventario_Ejercicio_18 observador : observadores) {
            observador.inventarioModificado(evento);
        }
    }

    public Producto_Inventario_Ejercicio_18 getProducto(String codigoProducto) {
        return productos.get(codigoProducto);
    }
}
