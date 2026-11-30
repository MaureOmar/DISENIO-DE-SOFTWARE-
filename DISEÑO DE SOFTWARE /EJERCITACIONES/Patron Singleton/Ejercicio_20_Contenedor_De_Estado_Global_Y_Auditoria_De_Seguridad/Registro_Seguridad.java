import java.time.Instant;

public final class Registro_Seguridad {

    //Los atributos finales impiden modificar un registro despues de crearlo.
    private final String identificadorSesion;
    private final Instant marcaTiempo;
    private final String accion;
    private final String detalle;

    public Registro_Seguridad(String identificadorSesion, Instant marcaTiempo, String accion, String detalle) {
        this.identificadorSesion = identificadorSesion;
        this.marcaTiempo = marcaTiempo;
        this.accion = accion;
        this.detalle = detalle;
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
