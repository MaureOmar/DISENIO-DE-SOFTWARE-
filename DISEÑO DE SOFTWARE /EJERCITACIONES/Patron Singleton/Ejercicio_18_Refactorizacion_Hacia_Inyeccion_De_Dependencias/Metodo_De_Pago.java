public interface Metodo_De_Pago {

    boolean registrarPago(String concepto, double importe);

    int obtenerCantidadPagos();
}
