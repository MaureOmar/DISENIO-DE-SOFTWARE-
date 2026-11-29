//Observador concreto: texto que describe el estado de la conexion.
public class Texto_Estado_Conexion_Ejercicio_12 implements Observador_Conexion_Ejercicio_12 {

    private String descripcion = "Sin conexion";

    @Override
    public void estadoConexionCambiado(Estado_Conexion_Ejercicio_12 estado) {
        if (estado == Estado_Conexion_Ejercicio_12.CONECTADA) {
            descripcion = "Conectado a internet";
        } else if (estado == Estado_Conexion_Ejercicio_12.INTERMITENTE) {
            descripcion = "Conexion intermitente";
        } else {
            descripcion = "Sin conexion";
        }

        System.out.println("[TEXTO] Nuevo mensaje: " + descripcion);
    }

    public String getDescripcion() {
        return descripcion;
    }
}
