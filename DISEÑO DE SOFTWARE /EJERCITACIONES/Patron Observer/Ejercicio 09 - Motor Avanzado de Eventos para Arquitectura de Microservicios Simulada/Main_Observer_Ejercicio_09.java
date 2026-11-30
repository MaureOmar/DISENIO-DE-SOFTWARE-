import java.util.HashMap;
import java.util.Map;

public class Main_Observer_Ejercicio_09 {

    public static void main(String[] args) throws InterruptedException {
    System.out.println("=== EJERCICIO 09 | OBSERVER | Motor Avanzado de Eventos para Arquitectura de Microservicios Simulada ===");
        Bus_Eventos_Ejercicio_09 bus = new Bus_Eventos_Ejercicio_09();

        Servicio_Notificaciones_Ejercicio_09 notificaciones = new Servicio_Notificaciones_Ejercicio_09();
        Servicio_Pagos_Ejercicio_09 pagos = new Servicio_Pagos_Ejercicio_09();
        Observador_Con_Error_Ejercicio_09 observadorConError = new Observador_Con_Error_Ejercicio_09();

        //Cada servicio se suscribe a los tipos de evento que le interesan.
        bus.suscribir(Tipo_Evento_Ejercicio_09.USUARIO_REGISTRADO, notificaciones);
        bus.suscribir(Tipo_Evento_Ejercicio_09.USUARIO_REGISTRADO, observadorConError);
        bus.suscribir(Tipo_Evento_Ejercicio_09.PAGO_APROBADO, pagos);

        Map<String, String> datosUsuario = new HashMap<>();
        datosUsuario.put("correo", "omar@correo.com");
        bus.publicar(new Evento_Ejercicio_09(Tipo_Evento_Ejercicio_09.USUARIO_REGISTRADO,
                "Nuevo usuario registrado", datosUsuario));

        Map<String, String> datosPago = new HashMap<>();
        datosPago.put("monto", "12500.00");
        datosPago.put("metodo", "Tarjeta");
        bus.publicar(new Evento_Ejercicio_09(Tipo_Evento_Ejercicio_09.PAGO_APROBADO,
                "Pago aprobado", datosPago));

        //Una suscripcion puede cancelarse en caliente.
        bus.desuscribir(Tipo_Evento_Ejercicio_09.USUARIO_REGISTRADO, notificaciones);

        Map<String, String> datosUsuario2 = new HashMap<>();
        datosUsuario2.put("correo", "sandra@correo.com");
        bus.publicar(new Evento_Ejercicio_09(Tipo_Evento_Ejercicio_09.USUARIO_REGISTRADO,
                "Segundo usuario registrado", datosUsuario2));

        //Se espera el procesamiento asincronico antes de terminar.
        bus.cerrar();

        System.out.println("Suscriptores de USUARIO_REGISTRADO: "
                + bus.getCantidadSuscriptores(Tipo_Evento_Ejercicio_09.USUARIO_REGISTRADO));
        System.out.println("Suscriptores de PAGO_APROBADO: "
                + bus.getCantidadSuscriptores(Tipo_Evento_Ejercicio_09.PAGO_APROBADO));
    }
}
