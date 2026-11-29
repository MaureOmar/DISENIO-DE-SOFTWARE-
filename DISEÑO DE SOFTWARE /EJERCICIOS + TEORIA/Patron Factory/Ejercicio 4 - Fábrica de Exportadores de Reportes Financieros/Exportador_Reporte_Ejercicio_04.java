//Producto comun para los distintos formatos de exportacion.
public interface Exportador_Reporte_Ejercicio_04 {

    void exportar(Reporte_Financiero_Ejercicio_04 reporte);

    String obtenerFormato();
}
