import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

//Producto concreto que almacena las alertas en un archivo.
public class Alerta_Archivo_Ejercicio_13 implements Alerta_Ejercicio_13 {

    private final Path archivo;

    public Alerta_Archivo_Ejercicio_13(Path archivo) {
        this.archivo = archivo;
        prepararArchivo();
    }

    @Override
    public synchronized void enviarAlerta(String mensaje) {
        String linea = LocalDateTime.now() + " | " + mensaje + System.lineSeparator();

        try {
            Files.writeString(archivo, linea, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException excepcion) {
            throw new IllegalStateException("No se pudo escribir la alerta en el archivo.", excepcion);
        }
    }

    @Override
    public String obtenerCanal() {
        return "Archivo de registro: " + archivo.getFileName();
    }

    private void prepararArchivo() {
        try {
            Path directorio = archivo.toAbsolutePath().getParent();
            if (directorio != null) {
                Files.createDirectories(directorio);
            }

            if (!Files.exists(archivo)) {
                Files.writeString(archivo, "Registro de alertas del sistema"
                        + System.lineSeparator(), StandardOpenOption.CREATE);
            }
        } catch (IOException excepcion) {
            throw new IllegalStateException("No se pudo preparar el archivo de alertas.", excepcion);
        }
    }
}
