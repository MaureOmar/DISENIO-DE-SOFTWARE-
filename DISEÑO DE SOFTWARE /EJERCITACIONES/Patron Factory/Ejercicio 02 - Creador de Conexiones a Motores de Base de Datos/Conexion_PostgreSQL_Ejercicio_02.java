//Producto concreto que representa una conexion configurada para PostgreSQL.
public class Conexion_PostgreSQL_Ejercicio_02 implements Conexion_Base_Datos_Ejercicio_02 {

    private final String servidor;
    private final int puerto;
    private final String baseDatos;
    private final String usuario;
    private boolean conectada;

    public Conexion_PostgreSQL_Ejercicio_02(String servidor, int puerto, String baseDatos, String usuario) {
        this.servidor = servidor;
        this.puerto = puerto;
        this.baseDatos = baseDatos;
        this.usuario = usuario;
        this.conectada = true;
    }

    @Override
    public void ejecutarConsultaPrueba(String consulta) {
        if (conectada) {
            System.out.println("PostgreSQL ejecuto la consulta: " + consulta);
        } else {
            System.out.println("PostgreSQL no esta conectado.");
        }
    }

    @Override
    public String obtenerMotor() {
        return "PostgreSQL - " + servidor + ":" + puerto + "/" + baseDatos + " (" + usuario + ")";
    }

    @Override
    public boolean estaConectada() {
        return conectada;
    }
}
