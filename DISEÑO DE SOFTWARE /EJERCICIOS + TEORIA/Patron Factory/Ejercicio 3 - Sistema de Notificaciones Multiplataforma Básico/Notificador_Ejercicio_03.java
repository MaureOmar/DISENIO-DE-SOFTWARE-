//Producto comun: cualquier canal recibe y envia el mismo mensaje.
public interface Notificador_Ejercicio_03 {

    void enviar(String mensaje);

    String obtenerCanal();
}
