//Producto concreto para el protocolo HTTP.
public class Conector_HTTP_Ejercicio_09 extends Conector_IoT_Base_Ejercicio_09 {

    public Conector_HTTP_Ejercicio_09(Configuracion_Conector_IoT_Ejercicio_09 configuracion) {
        super(configuracion);
    }

    @Override
    public synchronized void inicializar() {
        String direccion = obtenerConfiguracion().getDireccionServidor();
        if (!direccion.startsWith("http://") && !direccion.startsWith("https://")) {
            throw new Excepcion_Protocolo_IoT_Ejercicio_09("HTTP requiere una direccion http:// o https://.");
        }

        super.inicializar();
        System.out.println("Protocolo HTTP inicializado con espera segura de "
                + obtenerConfiguracion().getTiempoEsperaMilisegundos() + " ms.");
    }
}
