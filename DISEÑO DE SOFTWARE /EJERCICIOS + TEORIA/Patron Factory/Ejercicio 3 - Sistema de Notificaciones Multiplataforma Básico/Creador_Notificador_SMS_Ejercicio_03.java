//Creador concreto especializado en notificaciones por SMS.
public class Creador_Notificador_SMS_Ejercicio_03 extends Creador_Notificador_Ejercicio_03 {

    private final String numeroTelefono;

    public Creador_Notificador_SMS_Ejercicio_03(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    @Override
    public Notificador_Ejercicio_03 crearNotificador() {
        return new Notificador_SMS_Ejercicio_03(numeroTelefono);
    }
}
