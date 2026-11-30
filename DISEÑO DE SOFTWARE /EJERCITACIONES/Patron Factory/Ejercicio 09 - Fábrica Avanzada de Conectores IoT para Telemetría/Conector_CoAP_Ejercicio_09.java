//Producto concreto para el protocolo CoAP.
public class Conector_CoAP_Ejercicio_09 extends Conector_IoT_Base_Ejercicio_09 {

    public Conector_CoAP_Ejercicio_09(Configuracion_Conector_IoT_Ejercicio_09 configuracion) {
        super(configuracion);
    }

    @Override
    public synchronized void inicializar() {
        String direccion = obtenerConfiguracion().getDireccionServidor();
        if (!direccion.startsWith("coap://") && !direccion.startsWith("coaps://")) {
            throw new Excepcion_Protocolo_IoT_Ejercicio_09("CoAP requiere una direccion coap:// o coaps://.");
        }

        super.inicializar();
        System.out.println("Protocolo CoAP inicializado con espera segura de "
                + obtenerConfiguracion().getTiempoEsperaMilisegundos() + " ms.");
    }
}
