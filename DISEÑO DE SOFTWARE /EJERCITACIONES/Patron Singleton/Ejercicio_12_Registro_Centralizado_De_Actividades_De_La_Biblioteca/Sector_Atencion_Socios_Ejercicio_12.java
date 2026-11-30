public class Sector_Atencion_Socios_Ejercicio_12 {

    private final Registro_Actividades_Biblioteca_Ejercicio_12 registro;

    public Sector_Atencion_Socios_Ejercicio_12() {
        registro = Registro_Actividades_Biblioteca_Ejercicio_12.getInstancia();
    }

    public boolean registrarActividad(String descripcion) {
        return registro.registrarActividad("Atencion a socios", descripcion);
    }

    public Registro_Actividades_Biblioteca_Ejercicio_12 obtenerRegistro() {
        return registro;
    }
}
