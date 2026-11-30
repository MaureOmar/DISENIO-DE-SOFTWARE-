public class Sector_Prestamos_Ejercicio_12 {

    private final Registro_Actividades_Biblioteca_Ejercicio_12 registro;

    public Sector_Prestamos_Ejercicio_12() {
        registro = Registro_Actividades_Biblioteca_Ejercicio_12.getInstancia();
    }

    public boolean registrarActividad(String descripcion) {
        return registro.registrarActividad("Prestamos", descripcion);
    }

    public Registro_Actividades_Biblioteca_Ejercicio_12 obtenerRegistro() {
        return registro;
    }
}
