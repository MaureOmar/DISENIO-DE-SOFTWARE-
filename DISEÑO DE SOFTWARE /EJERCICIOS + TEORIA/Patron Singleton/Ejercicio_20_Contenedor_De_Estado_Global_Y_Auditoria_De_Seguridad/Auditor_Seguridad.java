import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Auditor_Seguridad {

    //La inicializacion estatica y final evita instancias duplicadas.
    private static final Auditor_Seguridad Instancia = new Auditor_Seguridad();

    private final List<Registro_Seguridad> registros = new ArrayList<>();
    private Instant ultimaMarcaTiempo;

    private Auditor_Seguridad() {
    }

    public static Auditor_Seguridad getInstancia() {
        return Instancia;
    }

    //El metodo sincronizado protege la carga y conserva el orden cronologico.
    public synchronized boolean registrarEvento(String identificadorSesion, String accion, String detalle) {
        if (identificadorSesion == null || identificadorSesion.isBlank()
                || accion == null || accion.isBlank()) {
            return false;
        }

        Instant ahora = Instant.now();

        //Si el reloj repite o retrocede, ajustamos la marca para un orden estricto.
        if (ultimaMarcaTiempo != null && !ahora.isAfter(ultimaMarcaTiempo)) {
            ahora = ultimaMarcaTiempo.plusNanos(1);
        }

        registros.add(new Registro_Seguridad(identificadorSesion, ahora, accion, detalle));
        ultimaMarcaTiempo = ahora;
        return true;
    }

    public synchronized int obtenerCantidadRegistros() {
        return registros.size();
    }

    public synchronized List<Registro_Seguridad> obtenerTrazaCompleta() {
        //List.copyOf entrega una copia que el exterior no puede modificar.
        return List.copyOf(registros);
    }

    public synchronized String exportarTraza() {
        StringBuilder traza = new StringBuilder();

        for (int i = 0; i < registros.size(); i++) {
            Registro_Seguridad registro = registros.get(i);
            traza.append(i + 1).append(". ")
                    .append(registro.getMarcaTiempo()).append(" | ")
                    .append(registro.getIdentificadorSesion()).append(" | ")
                    .append(registro.getAccion()).append(" | ")
                    .append(registro.getDetalle()).append("\n");
        }

        if (traza.isEmpty()) {
            return "Todavia no hay eventos auditados.";
        }

        return traza.toString();
    }
}
