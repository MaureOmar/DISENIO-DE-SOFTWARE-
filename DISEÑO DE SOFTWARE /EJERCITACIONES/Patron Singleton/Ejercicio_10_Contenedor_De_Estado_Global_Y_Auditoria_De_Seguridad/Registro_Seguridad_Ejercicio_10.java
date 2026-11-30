import java.time.Instant;

public final class Registro_Seguridad_Ejercicio_10 {

    //Los atributos finales y la ausencia de setters vuelven inmutable el registro.
    private final long numeroSecuencia;
    private final String identificadorSesion;
    private final Instant marcaTiempo;
    private final String accion;
    private final String detalle;

    public Registro_Seguridad_Ejercicio_10(long numeroSecuencia, String identificadorSesion,
                                           Instant marcaTiempo, String accion, String detalle) {
        this.numeroSecuencia = numeroSecuencia;
        this.identificadorSesion = identificadorSesion;
        this.marcaTiempo = marcaTiempo;
        this.accion = accion;
        this.detalle = detalle;
    }

    public long getNumeroSecuencia() {
        return numeroSecuencia;
    }

    public String getIdentificadorSesion() {
        return identificadorSesion;
    }

    public Instant getMarcaTiempo() {
        return marcaTiempo;
    }

    public String getAccion() {
        return accion;
    }

    public String getDetalle() {
        return detalle;
    }
}
