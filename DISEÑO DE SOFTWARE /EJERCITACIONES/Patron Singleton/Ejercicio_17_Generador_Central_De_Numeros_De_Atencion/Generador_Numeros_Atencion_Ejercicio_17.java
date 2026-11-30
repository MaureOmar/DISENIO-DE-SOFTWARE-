import java.util.ArrayList;
import java.util.List;

public class Generador_Numeros_Atencion_Ejercicio_17 {

    private static final Generador_Numeros_Atencion_Ejercicio_17 Instancia = new Generador_Numeros_Atencion_Ejercicio_17();

    private int ultimoNumeroEmitido;
    private final List<Numero_Atencion_Ejercicio_17> historial = new ArrayList<>();

    private Generador_Numeros_Atencion_Ejercicio_17() {
    }

    public static Generador_Numeros_Atencion_Ejercicio_17 getInstancia() {
        return Instancia;
    }

    public synchronized int generarNumero(String terminal) {
        if (terminal == null || terminal.isBlank()) {
            throw new IllegalArgumentException("La terminal no puede estar vacia.");
        }

        ultimoNumeroEmitido++;
        historial.add(new Numero_Atencion_Ejercicio_17(ultimoNumeroEmitido, terminal));
        return ultimoNumeroEmitido;
    }

    //La consulta no modifica ni incrementa el contador.
    public synchronized int obtenerUltimoNumeroEmitido() {
        return ultimoNumeroEmitido;
    }

    public synchronized List<Numero_Atencion_Ejercicio_17> obtenerHistorial() {
        return List.copyOf(historial);
    }
}
