//Producto concreto que representa una conexion configurada para SQLite.
public class Conexion_SQLite_Ejercicio_02 implements Conexion_Base_Datos_Ejercicio_02 {

    private final String rutaArchivo;
    private boolean conectada;

    public Conexion_SQLite_Ejercicio_02(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        this.conectada = true;
    }

    @Override
    public void ejecutarConsultaPrueba(String consulta) {
        if (conectada) {
            System.out.println("SQLite ejecuto la consulta: " + consulta);
        } else {
            System.out.println("SQLite no esta conectado.");
        }
    }

    @Override
    public String obtenerMotor() {
        return "SQLite - " + rutaArchivo;
    }

    @Override
    public boolean estaConectada() {
        return conectada;
    }
}
