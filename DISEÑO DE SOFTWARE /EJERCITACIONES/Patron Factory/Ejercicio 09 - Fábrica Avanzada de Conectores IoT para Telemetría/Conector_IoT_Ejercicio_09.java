//Producto comun para los conectores de telemetria.
public interface Conector_IoT_Ejercicio_09 {

    void inicializar();

    void conectar();

    void enviarTelemetria(String clave, double valor);

    String obtenerEstado();

    void cerrar();
}
