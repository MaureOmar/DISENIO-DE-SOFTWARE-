//Creador concreto que sabe construir conexiones SQLite.
public class Creador_Conexion_SQLite_Ejercicio_02 extends Creador_Conexion_Ejercicio_02 {

    private final String rutaArchivo;

    public Creador_Conexion_SQLite_Ejercicio_02(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public Conexion_Base_Datos_Ejercicio_02 crearConexion() {
        return new Conexion_SQLite_Ejercicio_02(rutaArchivo);
    }
}
