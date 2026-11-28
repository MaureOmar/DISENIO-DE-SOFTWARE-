import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Auditor_Seguridad_Ejercicio_10 {

    //Java inicializa una sola vez este atributo estatico y final.
    private static final Auditor_Seguridad_Ejercicio_10 Instancia = new Auditor_Seguridad_Ejercicio_10();

    private final List<Registro_Seguridad_Ejercicio_10> registros = new ArrayList<>();
    private Instant ultimaMarcaTiempo;
    private long ultimoNumeroSecuencia;

    private Auditor_Seguridad_Ejercicio_10() {
    }

    public static Auditor_Seguridad_Ejercicio_10 getInstancia() {
        return Instancia;
    }

    //La sincronizacion protege la carga y permite conservar un orden total estricto.
    public synchronized boolean registrarEvento(String identificadorSesion, String accion, String detalle) {
        if (identificadorSesion == null || identificadorSesion.isBlank()
                || accion == null || accion.isBlank()) {
            return false;
        }

        Instant ahora = Instant.now();

        //Corregimos una posible repeticion o retroceso del reloj del sistema.
        if (ultimaMarcaTiempo != null && !ahora.isAfter(ultimaMarcaTiempo)) {
            ahora = ultimaMarcaTiempo.plusNanos(1);
        }

        ultimoNumeroSecuencia++;
        registros.add(new Registro_Seguridad_Ejercicio_10(
                ultimoNumeroSecuencia, identificadorSesion, ahora, accion, detalle));
        ultimaMarcaTiempo = ahora;
        return true;
    }

    public synchronized int obtenerCantidadRegistros() {
        return registros.size();
    }

    public synchronized List<Registro_Seguridad_Ejercicio_10> obtenerTrazaCompleta() {
        //Entregamos una copia inmutable para proteger el estado interno del auditor.
        return List.copyOf(registros);
    }

    public synchronized String exportarTraza() {
        StringBuilder traza = new StringBuilder();

        for (int i = 0; i < registros.size(); i++) {
            Registro_Seguridad_Ejercicio_10 registro = registros.get(i);
            traza.append(registro.getNumeroSecuencia()).append(". ")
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
