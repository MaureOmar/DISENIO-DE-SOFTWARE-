import java.time.LocalTime;

public class Configuracion_Hospital_Ejercicio_16 {

    //La instancia se crea solamente cuando se solicita por primera vez.
    private static Configuracion_Hospital_Ejercicio_16 instancia;

    private String nombreHospital;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private int duracionTurnosMinutos;

    private Configuracion_Hospital_Ejercicio_16() {
        nombreHospital = "Hospital Central";
        horarioApertura = LocalTime.of(8, 0);
        horarioCierre = LocalTime.of(18, 0);
        duracionTurnosMinutos = 30;
    }

    public static synchronized Configuracion_Hospital_Ejercicio_16 getInstancia() {
        if (instancia == null) {
            instancia = new Configuracion_Hospital_Ejercicio_16();
        }

        return instancia;
    }

    public String getNombreHospital() {
        return nombreHospital;
    }

    public void setNombreHospital(String nombreHospital) {
        if (nombreHospital == null || nombreHospital.isBlank()) {
            throw new IllegalArgumentException("El nombre del hospital no puede estar vacio.");
        }

        this.nombreHospital = nombreHospital;
    }

    public LocalTime getHorarioApertura() {
        return horarioApertura;
    }

    public void setHorarioApertura(LocalTime horarioApertura) {
        if (horarioApertura == null || !horarioApertura.isBefore(horarioCierre)) {
            throw new IllegalArgumentException("La apertura debe ser anterior al cierre.");
        }

        this.horarioApertura = horarioApertura;
    }

    public LocalTime getHorarioCierre() {
        return horarioCierre;
    }

    public void setHorarioCierre(LocalTime horarioCierre) {
        if (horarioCierre == null || !horarioCierre.isAfter(horarioApertura)) {
            throw new IllegalArgumentException("El cierre debe ser posterior a la apertura.");
        }

        this.horarioCierre = horarioCierre;
    }

    public int getDuracionTurnosMinutos() {
        return duracionTurnosMinutos;
    }

    public void setDuracionTurnosMinutos(int duracionTurnosMinutos) {
        if (duracionTurnosMinutos <= 0) {
            throw new IllegalArgumentException("La duracion del turno debe ser mayor que cero.");
        }

        this.duracionTurnosMinutos = duracionTurnosMinutos;
    }
}
