import java.util.ArrayList;
import java.util.List;

public class Pasarela_De_Pago implements Metodo_De_Pago {

    //La inicializacion estatica y final garantiza una sola instancia.
    private static final Pasarela_De_Pago Instancia = new Pasarela_De_Pago();

    private final List<String> pagosRegistrados = new ArrayList<>();

    //El constructor privado impide crear la pasarela desde otras clases.
    private Pasarela_De_Pago() {
    }

    //Punto de acceso controlado a la unica instancia.
    public static Pasarela_De_Pago getInstancia() {
        return Instancia;
    }

    @Override
    public boolean registrarPago(String concepto, double importe) {
        if (concepto == null || concepto.isBlank() || importe <= 0) {
            return false;
        }

        pagosRegistrados.add(concepto + " - $" + importe);
        System.out.println("Pago registrado: " + concepto + " - $" + importe);
        return true;
    }

    @Override
    public int obtenerCantidadPagos() {
        return pagosRegistrados.size();
    }
}
