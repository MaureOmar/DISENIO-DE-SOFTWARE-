public class Reporte_De_Cobros_Ejercicio_8 {

    //La interfaz permite usar la pasarela real o un doble de prueba.
    private final Metodo_De_Pago_Ejercicio_8 pasarela;

    public Reporte_De_Cobros_Ejercicio_8(Metodo_De_Pago_Ejercicio_8 pasarela) {
        this.pasarela = pasarela;
    }

    public void mostrarCantidadRegistrada() {
        System.out.println("Cobros registrados: " + pasarela.obtenerCantidadCobros());
    }
}
