public class Servicio_De_Cobro_Ejercicio_8 {

    //El consumidor recibe la dependencia y no llama a getInstancia().
    private final Metodo_De_Pago_Ejercicio_8 pasarela;

    public Servicio_De_Cobro_Ejercicio_8(Metodo_De_Pago_Ejercicio_8 pasarela) {
        this.pasarela = pasarela;
    }

    public boolean confirmarCobro(String codigo, double importe) {
        return pasarela.registrarCobro("Cobro " + codigo, importe);
    }
}
