//Creador concreto para el disco local.
public class Creador_Almacenamiento_Local_Ejercicio_12 extends Creador_Almacenamiento_Ejercicio_12 {

    private final String directorio;

    public Creador_Almacenamiento_Local_Ejercicio_12(String directorio) {
        this.directorio = directorio;
    }

    @Override
    public Almacenamiento_Archivos_Ejercicio_12 crearAlmacenamiento() {
        return new Almacenamiento_Local_Ejercicio_12(directorio);
    }
}
