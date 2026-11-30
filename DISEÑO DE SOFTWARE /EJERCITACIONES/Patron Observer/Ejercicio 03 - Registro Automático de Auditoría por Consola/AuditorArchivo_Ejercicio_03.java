import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

//Observador concreto: auditor que guarda el historial en un archivo de texto.
public class AuditorArchivo_Ejercicio_03 implements Observador_Auditoria_Ejercicio_03 {

    private static final String NOMBRE_ARCHIVO = "auditoria-empleados.txt";

    @Override
    public void registrarOperacion(String operacion, Empleado_Ejercicio_03 empleado, String detalle) {
        String linea = operacion + " | Id: " + empleado.getId() + " | " + empleado.getNombre() + " | " + detalle;

        try (PrintWriter archivo = new PrintWriter(Files.newBufferedWriter(Path.of(NOMBRE_ARCHIVO),
                StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND))) {
            archivo.println(linea);
            System.out.println("[AUDITORIA ARCHIVO] Registro guardado en " + NOMBRE_ARCHIVO + ": " + linea);
        } catch (IOException excepcion) {
            System.out.println("[AUDITORIA ARCHIVO] No se pudo escribir el archivo: " + excepcion.getMessage());
        }
    }
}
