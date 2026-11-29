//Creador concreto que sabe construir conexiones PostgreSQL.
public class Creador_Conexion_PostgreSQL_Ejercicio_02 extends Creador_Conexion_Ejercicio_02 {

    private final String servidor;
    private final int puerto;
    private final String baseDatos;
    private final String usuario;

    public Creador_Conexion_PostgreSQL_Ejercicio_02(String servidor, int puerto, String baseDatos, String usuario) {
        this.servidor = servidor;
        this.puerto = puerto;
        this.baseDatos = baseDatos;
        this.usuario = usuario;
    }

    @Override
    public Conexion_Base_Datos_Ejercicio_02 crearConexion() {
        return new Conexion_PostgreSQL_Ejercicio_02(servidor, puerto, baseDatos, usuario);
    }
}
