//Consumidor: solo conoce el contrato del producto y el creador base.
public class Servicio_Notificaciones_Ejercicio_03 {

    private final Creador_Notificador_Ejercicio_03 creador;

    public Servicio_Notificaciones_Ejercicio_03(Creador_Notificador_Ejercicio_03 creador) {
        this.creador = creadorValidado(creador);
    }

    public void notificar(String mensaje) {
        Notificador_Ejercicio_03 notificador = creador.crearNotificador();
        System.out.println("Usando el canal: " + notificador.obtenerCanal());
        notificador.enviar(mensaje);
    }

    private Creador_Notificador_Ejercicio_03 creadorValidado(Creador_Notificador_Ejercicio_03 creador) {
        if (creador == null) {
            throw new IllegalArgumentException("El creador de notificaciones no puede ser nulo.");
        }

        return creador;
    }
}
