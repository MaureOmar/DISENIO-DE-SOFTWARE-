//Interfaz Observer para las notificaciones de cotizacion.
public interface Observador_Cotizacion_Ejercicio_06 {

    void precioActualizado(String simbolo, double precioAnterior, double precioNuevo,
                           double variacionPorcentual);
}
