//Observador concreto: servicio de facturacion.
public class Servicio_Facturacion_Ejercicio_18 implements Observador_Inventario_Ejercicio_18 {

    private double facturado;

    @Override
    public void inventarioModificado(Evento_Inventario_Ejercicio_18 evento) {
        if (evento.getTipo() == Tipo_Evento_Inventario_Ejercicio_18.SALIDA_STOCK) {
            facturado += evento.getMontoTotal();
            System.out.println("[FACTURACION] Factura generada por " + evento.getCantidad()
                    + " unidades de " + evento.getNombreProducto() + " | Total: $"
                    + evento.getMontoTotal());
        }
    }

    public double getFacturado() {
        return facturado;
    }
}
