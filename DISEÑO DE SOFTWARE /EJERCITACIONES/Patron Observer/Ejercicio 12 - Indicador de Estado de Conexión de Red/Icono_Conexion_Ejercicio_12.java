//Observador concreto: icono que representa la conexion.
public class Icono_Conexion_Ejercicio_12 implements Observador_Conexion_Ejercicio_12 {

    private String simbolo = "X";

    @Override
    public void estadoConexionCambiado(Estado_Conexion_Ejercicio_12 estado) {
        if (estado == Estado_Conexion_Ejercicio_12.CONECTADA) {
            simbolo = "WIFI";
        } else if (estado == Estado_Conexion_Ejercicio_12.INTERMITENTE) {
            simbolo = "WIFI?";
        } else {
            simbolo = "X";
        }

        System.out.println("[ICONO] Nuevo icono de conexion: " + simbolo);
    }

    public String getSimbolo() {
        return simbolo;
    }
}
