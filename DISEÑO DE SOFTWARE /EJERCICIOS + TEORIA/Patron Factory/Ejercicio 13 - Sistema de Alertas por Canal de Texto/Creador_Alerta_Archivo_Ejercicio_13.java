import java.nio.file.Path;

//Creador concreto para alertas almacenadas en archivo.
public class Creador_Alerta_Archivo_Ejercicio_13 extends Creador_Alerta_Ejercicio_13 {

    private final Path archivo;

    public Creador_Alerta_Archivo_Ejercicio_13(Path archivo) {
        this.archivo = archivo;
    }

    @Override
    public Alerta_Ejercicio_13 crearAlerta() {
        return new Alerta_Archivo_Ejercicio_13(archivo);
    }
}
