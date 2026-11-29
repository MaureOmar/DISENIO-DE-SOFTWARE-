import java.util.ArrayList;
import java.util.List;

//Sujeto Observable: el producto avisa cuando su precio disminuye.
public class Producto_Ejercicio_14 {

    private final String nombre;
    private final List<Observador_Producto_Ejercicio_14> observadores = new ArrayList<>();
    private double precio;

    public Producto_Ejercicio_14(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    //Registra un observador del producto.
    public void registrarObservador(Observador_Producto_Ejercicio_14 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Observador registrado para " + nombre);
        }
    }

    //Elimina un observador del producto.
    public void removerObservador(Observador_Producto_Ejercicio_14 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Observador eliminado de " + nombre);
        }
    }

    //Actualiza el precio y notifica solo cuando el precio disminuye.
    public void actualizarPrecio(double nuevoPrecio) {
        double precioAnterior = this.precio;
        this.precio = nuevoPrecio;

        if (nuevoPrecio < precioAnterior) {
            double descuento = ((precioAnterior - nuevoPrecio) / precioAnterior) * 100.0;
            System.out.println(nombre + " bajo de " + precioAnterior + " a " + nuevoPrecio
                    + " (" + String.format("%.2f", descuento) + "% de descuento)");

            for (Observador_Producto_Ejercicio_14 observador : observadores) {
                observador.precioActualizado(nombre, precioAnterior, nuevoPrecio, descuento);
            }
        } else {
            System.out.println(nombre + " cambio su precio a " + nuevoPrecio + " (sin descuento).");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }
}
