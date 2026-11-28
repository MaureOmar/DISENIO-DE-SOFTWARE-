public class Modulo_Consultas_Ejercicio_11 {

    private final Configuracion_Biblioteca_Ejercicio_11 configuracion;

    public Modulo_Consultas_Ejercicio_11() {
        configuracion = Configuracion_Biblioteca_Ejercicio_11.getInstancia();
    }

    public String obtenerNombreBiblioteca() {
        return configuracion.getNombreBiblioteca();
    }

    public int obtenerMaximoLibrosPorSocio() {
        return configuracion.getMaximoLibrosPorSocio();
    }

    public int obtenerPlazoDevolucionDias() {
        return configuracion.getPlazoDevolucionDias();
    }

    public Configuracion_Biblioteca_Ejercicio_11 obtenerConfiguracion() {
        return configuracion;
    }
}
