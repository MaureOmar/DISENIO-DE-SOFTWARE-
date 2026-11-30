public class Reporte_De_Pagos {

    //La interfaz permite reemplazar la pasarela durante las pruebas.
    private final Metodo_De_Pago pasarela;

    public Reporte_De_Pagos(Metodo_De_Pago pasarela) {
        this.pasarela = pasarela;
    }

    public void mostrarCantidadRegistrada() {
        System.out.println("Pagos registrados: " + pasarela.obtenerCantidadPagos());
    }
}
