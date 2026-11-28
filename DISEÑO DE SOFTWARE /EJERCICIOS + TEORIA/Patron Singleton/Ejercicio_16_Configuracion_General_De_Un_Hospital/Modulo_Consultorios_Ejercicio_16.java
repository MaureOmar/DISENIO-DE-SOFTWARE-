public class Modulo_Consultorios_Ejercicio_16 {

    private final Configuracion_Hospital_Ejercicio_16 configuracion;

    public Modulo_Consultorios_Ejercicio_16() {
        configuracion = Configuracion_Hospital_Ejercicio_16.getInstancia();
    }

    public String obtenerNombreHospital() {
        return configuracion.getNombreHospital();
    }

    public String obtenerHorario() {
        return configuracion.getHorarioApertura() + " - " + configuracion.getHorarioCierre();
    }

    public int obtenerDuracionTurnos() {
        return configuracion.getDuracionTurnosMinutos();
    }

    public Configuracion_Hospital_Ejercicio_16 obtenerConfiguracion() {
        return configuracion;
    }
}
