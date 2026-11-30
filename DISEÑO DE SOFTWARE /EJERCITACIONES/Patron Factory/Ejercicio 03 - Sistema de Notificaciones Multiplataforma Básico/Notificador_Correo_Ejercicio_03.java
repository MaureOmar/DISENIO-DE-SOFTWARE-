//Producto concreto para el canal de correo electronico.
public class Notificador_Correo_Ejercicio_03 implements Notificador_Ejercicio_03 {

    private final String direccionCorreo;

    public Notificador_Correo_Ejercicio_03(String direccionCorreo) {
        this.direccionCorreo = direccionCorreo;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("Correo enviado a " + direccionCorreo + ": " + mensaje);
    }

    @Override
    public String obtenerCanal() {
        return "Correo electronico";
    }
}
