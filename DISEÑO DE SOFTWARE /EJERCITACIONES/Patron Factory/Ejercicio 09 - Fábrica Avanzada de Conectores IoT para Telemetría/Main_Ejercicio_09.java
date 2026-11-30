public class Main_Ejercicio_09 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 09 | FACTORY METHOD | Fábrica Avanzada de Conectores IoT para Telemetría ===");
        Metricas_Conectores_IoT_Ejercicio_09 metricas = new Metricas_Conectores_IoT_Ejercicio_09();
        Registro_Factorias_IoT_Ejercicio_09 registro = new Registro_Factorias_IoT_Ejercicio_09(metricas);

        //Las factorias se registran durante la ejecucion y pueden ampliarse sin cambiar el registro.
        registro.registrarFactoria("MQTT", new Creador_Conector_MQTT_Ejercicio_09());
        registro.registrarFactoria("HTTP", new Creador_Conector_HTTP_Ejercicio_09());
        registro.registrarFactoria("CoAP", new Creador_Conector_CoAP_Ejercicio_09());

        Configuracion_Conector_IoT_Ejercicio_09 configuracionMQTT =
                new Configuracion_Conector_IoT_Ejercicio_09(
                        "MQTT", "mqtts://industrial.local:8883", "clave-segura-123", 3000);
        Configuracion_Conector_IoT_Ejercicio_09 configuracionHTTP =
                new Configuracion_Conector_IoT_Ejercicio_09(
                        "HTTP", "https://telemetria.local/api", "clave-segura-456", 5000);
        Configuracion_Conector_IoT_Ejercicio_09 configuracionCoAP =
                new Configuracion_Conector_IoT_Ejercicio_09(
                        "CoAP", "coaps://sensores.local:5684", "clave-segura-789", 2000);

        Conector_IoT_Ejercicio_09 conectorMQTT = registro.crearConector("MQTT", configuracionMQTT);
        conectorMQTT.conectar();
        conectorMQTT.enviarTelemetria("temperatura", 24.5);

        Conector_IoT_Ejercicio_09 conectorHTTP = registro.crearConector("HTTP", configuracionHTTP);
        conectorHTTP.conectar();
        conectorHTTP.enviarTelemetria("presion", 1012.3);

        Conector_IoT_Ejercicio_09 conectorCoAP = registro.crearConector("CoAP", configuracionCoAP);
        conectorCoAP.conectar();
        conectorCoAP.enviarTelemetria("humedad", 48.2);

        metricas.registrarEstado("MQTT", conectorMQTT.obtenerEstado());
        metricas.registrarEstado("HTTP", conectorHTTP.obtenerEstado());
        metricas.registrarEstado("COAP", conectorCoAP.obtenerEstado());

        System.out.println("Factorias registradas: " + registro.obtenerCantidadFactorias());
        System.out.println("Protocolos con metricas: " + metricas.obtenerCantidadProtocolos());

        try {
            registro.crearConector("MQTT", configuracionHTTP);
        } catch (Excepcion_Protocolo_IoT_Ejercicio_09 excepcion) {
            System.out.println("Error controlado: " + excepcion.getMessage());
        }
    }
}
