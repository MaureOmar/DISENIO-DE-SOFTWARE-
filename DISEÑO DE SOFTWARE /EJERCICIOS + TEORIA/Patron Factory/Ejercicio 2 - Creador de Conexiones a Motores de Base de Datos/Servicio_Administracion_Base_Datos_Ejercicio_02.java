//Logica de negocio: solicita una conexion al creador y utiliza solo el contrato comun.
public class Servicio_Administracion_Base_Datos_Ejercicio_02 {

    private final Creador_Conexion_Ejercicio_02 creador;

    public Servicio_Administracion_Base_Datos_Ejercicio_02(Creador_Conexion_Ejercicio_02 creador) {
        this.creador = creador;
    }

    public void probarConexion(String consulta) {
        Conexion_Base_Datos_Ejercicio_02 conexion = creador.crearConexion();
        System.out.println("Motor seleccionado: " + conexion.obtenerMotor());
        conexion.ejecutarConsultaPrueba(consulta);
    }
}
