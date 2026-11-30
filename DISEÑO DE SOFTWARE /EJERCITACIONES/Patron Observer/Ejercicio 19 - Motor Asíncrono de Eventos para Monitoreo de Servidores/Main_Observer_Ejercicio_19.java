public class Main_Observer_Ejercicio_19 {

    public static void main(String[] args) throws InterruptedException {
    System.out.println("=== EJERCICIO 19 | OBSERVER | Motor Asíncrono de Eventos para Monitoreo de Servidores ===");
        Bus_Eventos_Servidores_Ejercicio_19 bus = new Bus_Eventos_Servidores_Ejercicio_19();

        Monitor_Recursos_Ejercicio_19 monitor = new Monitor_Recursos_Ejercicio_19();
        Alerta_Severidad_Ejercicio_19 alertas = new Alerta_Severidad_Ejercicio_19();
        Observador_Con_Error_Ejercicio_19 observadorConError = new Observador_Con_Error_Ejercicio_19();

        //Los observadores se suscriben a las categorias que necesitan.
        for (Tipo_Recurso_Ejercicio_19 tipo : Tipo_Recurso_Ejercicio_19.values()) {
            bus.suscribir(tipo, monitor);
            bus.suscribir(tipo, alertas);
        }

        bus.suscribir(Tipo_Recurso_Ejercicio_19.CPU, observadorConError);

        bus.despachar(new Evento_Servidor_Ejercicio_19(Tipo_Recurso_Ejercicio_19.CPU,
                Severidad_Evento_Ejercicio_19.ADVERTENCIA, "srv-01", 78.0, 80.0,
                "Uso de CPU por debajo del limite"));
        bus.despachar(new Evento_Servidor_Ejercicio_19(Tipo_Recurso_Ejercicio_19.MEMORIA,
                Severidad_Evento_Ejercicio_19.CRITICO, "srv-01", 93.0, 85.0,
                "Memoria casi agotada"));
        bus.despachar(new Evento_Servidor_Ejercicio_19(Tipo_Recurso_Ejercicio_19.DISCO,
                Severidad_Evento_Ejercicio_19.INFO, "srv-02", 45.0, 85.0,
                "Espacio en disco disponible"));

        //Las suscripciones se pueden administrar durante la ejecucion.
        bus.desuscribir(Tipo_Recurso_Ejercicio_19.DISCO, monitor);
        bus.despachar(new Evento_Servidor_Ejercicio_19(Tipo_Recurso_Ejercicio_19.DISCO,
                Severidad_Evento_Ejercicio_19.CRITICO, "srv-02", 91.0, 85.0,
                "Disco casi lleno"));

        //Se espera el despacho asincronico antes de terminar.
        bus.cerrar();

        System.out.println("Suscriptores de CPU: " + bus.getCantidadSuscriptores(Tipo_Recurso_Ejercicio_19.CPU));
        System.out.println("Suscriptores de DISCO: " + bus.getCantidadSuscriptores(Tipo_Recurso_Ejercicio_19.DISCO));
    }
}
