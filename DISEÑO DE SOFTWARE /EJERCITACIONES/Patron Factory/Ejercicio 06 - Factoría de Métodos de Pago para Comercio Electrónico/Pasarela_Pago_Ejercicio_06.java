//Producto comun para todos los metodos de pago.
public interface Pasarela_Pago_Ejercicio_06 {

    Comprobante_Pago_Ejercicio_06 cobrar(String identificadorOrden, double monto);

    String obtenerNombre();
}
