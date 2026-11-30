public class Servicio_De_Pedidos {

    //La dependencia se recibe por constructor y no se crea dentro del consumidor.
    private final Metodo_De_Pago pasarela;

    public Servicio_De_Pedidos(Metodo_De_Pago pasarela) {
        this.pasarela = pasarela;
    }

    public boolean confirmarPedido(String codigo, double importe) {
        return pasarela.registrarPago("Pedido " + codigo, importe);
    }
}
