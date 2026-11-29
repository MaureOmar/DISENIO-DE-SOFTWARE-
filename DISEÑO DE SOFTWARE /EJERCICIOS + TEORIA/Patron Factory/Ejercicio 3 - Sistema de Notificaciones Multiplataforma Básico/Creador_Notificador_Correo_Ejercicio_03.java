//Creador concreto especializado en notificaciones por correo.
public class Creador_Notificador_Correo_Ejercicio_03 extends Creador_Notificador_Ejercicio_03 {

    private final String direccionCorreo;

    public Creador_Notificador_Correo_Ejercicio_03(String direccionCorreo) {
        this.direccionCorreo = direccionCorreo;
    }

    @Override
    public Notificador_Ejercicio_03 crearNotificador() {
        return new Notificador_Correo_Ejercicio_03(direccionCorreo);
    }
}
