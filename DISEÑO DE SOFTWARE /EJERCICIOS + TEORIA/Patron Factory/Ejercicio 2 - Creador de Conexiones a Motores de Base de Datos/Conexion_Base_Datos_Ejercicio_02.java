//Producto comun: define las operaciones disponibles para cualquier motor de base de datos.
public interface Conexion_Base_Datos_Ejercicio_02 {

    void ejecutarConsultaPrueba(String consulta);

    String obtenerMotor();

    boolean estaConectada();
}
