//Producto comun para los formatos de factura.
public interface Generador_Comprobante_Ejercicio_14 {

    void emitir(Datos_Factura_Ejercicio_14 datos);

    String obtenerFormato();
}
