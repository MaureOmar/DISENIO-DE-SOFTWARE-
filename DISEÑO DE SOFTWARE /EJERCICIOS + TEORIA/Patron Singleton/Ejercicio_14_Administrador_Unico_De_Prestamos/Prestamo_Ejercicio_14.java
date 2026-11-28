import java.time.LocalDate;

public class Prestamo_Ejercicio_14 {

    private final String identificadorEjemplar;
    private final String socio;
    private final LocalDate fecha;

    public Prestamo_Ejercicio_14(String identificadorEjemplar, String socio, LocalDate fecha) {
        this.identificadorEjemplar = identificadorEjemplar;
        this.socio = socio;
        this.fecha = fecha;
    }

    public String getIdentificadorEjemplar() {
        return identificadorEjemplar;
    }

    public String getSocio() {
        return socio;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}
