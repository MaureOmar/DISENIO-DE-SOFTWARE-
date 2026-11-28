import java.util.ArrayList;
import java.util.List;

public class Pasarela_De_Pago_Ejercicio_8 implements Metodo_De_Pago_Ejercicio_8 {

    //La inicializacion estatica y final garantiza una sola instancia en todo el proceso.
    private static final Pasarela_De_Pago_Ejercicio_8 Instancia = new Pasarela_De_Pago_Ejercicio_8();

    private final List<String> cobrosRegistrados = new ArrayList<>();

    //El constructor privado impide crear otras pasarelas desde fuera.
    private Pasarela_De_Pago_Ejercicio_8() {
    }

    //La propia pasarela conserva el control de acceso a su instancia unica.
    public static Pasarela_De_Pago_Ejercicio_8 getInstancia() {
        return Instancia;
    }

    @Override
    public boolean registrarCobro(String concepto, double importe) {
        if (concepto == null || concepto.isBlank() || importe <= 0) {
            return false;
        }

        cobrosRegistrados.add(concepto + " - $" + importe);
        System.out.println("Cobro registrado: " + concepto + " - $" + importe);
        return true;
    }

    @Override
    public int obtenerCantidadCobros() {
        return cobrosRegistrados.size();
    }
}
