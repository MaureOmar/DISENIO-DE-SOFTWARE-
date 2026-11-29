//Producto concreto para el canal de mensajes SMS.
public class Notificador_SMS_Ejercicio_03 implements Notificador_Ejercicio_03 {

    private final String numeroTelefono;

    public Notificador_SMS_Ejercicio_03(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("SMS enviado al numero " + numeroTelefono + ": " + mensaje);
    }

    @Override
    public String obtenerCanal() {
        return "SMS";
    }
}
