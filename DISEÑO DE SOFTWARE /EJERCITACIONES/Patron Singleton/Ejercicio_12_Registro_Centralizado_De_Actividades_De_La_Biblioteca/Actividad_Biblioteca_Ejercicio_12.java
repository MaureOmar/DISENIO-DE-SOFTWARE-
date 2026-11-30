import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Actividad_Biblioteca_Ejercicio_12 {

    private final LocalDateTime fechaHora;
    private final String sector;
    private final String descripcion;

    public Actividad_Biblioteca_Ejercicio_12(LocalDateTime fechaHora, String sector, String descripcion) {
        this.fechaHora = fechaHora;
        this.sector = sector;
        this.descripcion = descripcion;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public LocalDate getFecha() {
        return fechaHora.toLocalDate();
    }

    public LocalTime getHora() {
        return fechaHora.toLocalTime();
    }

    public String getSector() {
        return sector;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
