public class Main_Ejercicio_03 {

    public static void main(String[] args) {
        //El Main elige el creador, pero el servicio utiliza solamente la interfaz.
        Servicio_Notificaciones_Ejercicio_03 servicioCorreo = new Servicio_Notificaciones_Ejercicio_03(
                new Creador_Notificador_Correo_Ejercicio_03("omar@correo.com"));
        Servicio_Notificaciones_Ejercicio_03 servicioSMS = new Servicio_Notificaciones_Ejercicio_03(
                new Creador_Notificador_SMS_Ejercicio_03("+54 261 555 0100"));

        servicioCorreo.notificar("La biblioteca cerro a las 18:00.");
        servicioSMS.notificar("Su prestamo vence manana.");
    }
}
