//Creador concreto para el almacenamiento en la nube.
public class Creador_Almacenamiento_Nube_Ejercicio_12 extends Creador_Almacenamiento_Ejercicio_12 {

    private final String direccionServidor;

    public Creador_Almacenamiento_Nube_Ejercicio_12(String direccionServidor) {
        this.direccionServidor = direccionServidor;
    }

    @Override
    public Almacenamiento_Archivos_Ejercicio_12 crearAlmacenamiento() {
        return new Almacenamiento_Nube_Ejercicio_12(direccionServidor);
    }
}
