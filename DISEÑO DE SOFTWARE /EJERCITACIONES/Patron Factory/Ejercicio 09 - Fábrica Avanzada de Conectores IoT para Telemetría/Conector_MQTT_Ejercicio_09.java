//Producto concreto para el protocolo MQTT.
public class Conector_MQTT_Ejercicio_09 extends Conector_IoT_Base_Ejercicio_09 {

    public Conector_MQTT_Ejercicio_09(Configuracion_Conector_IoT_Ejercicio_09 configuracion) {
        super(configuracion);
    }

    @Override
    public synchronized void inicializar() {
        String direccion = obtenerConfiguracion().getDireccionServidor();
        if (!direccion.startsWith("mqtt://") && !direccion.startsWith("mqtts://")) {
            throw new Excepcion_Protocolo_IoT_Ejercicio_09("MQTT requiere una direccion mqtt:// o mqtts://.");
        }

        super.inicializar();
        System.out.println("Protocolo MQTT inicializado con espera segura de "
                + obtenerConfiguracion().getTiempoEsperaMilisegundos() + " ms.");
    }
}
