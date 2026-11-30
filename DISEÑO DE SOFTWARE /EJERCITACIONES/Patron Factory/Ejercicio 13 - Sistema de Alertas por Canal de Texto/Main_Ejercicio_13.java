import java.nio.file.Path;

public class Main_Ejercicio_13 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 13 | FACTORY METHOD | Sistema de Alertas por Canal de Texto ===");
        Path archivoAlertas = Path.of("registro-alertas.txt");

        Servicio_Alertas_Ejercicio_13 servicioConsola = new Servicio_Alertas_Ejercicio_13(
                new Creador_Alerta_Consola_Ejercicio_13());
        Servicio_Alertas_Ejercicio_13 servicioArchivo = new Servicio_Alertas_Ejercicio_13(
                new Creador_Alerta_Archivo_Ejercicio_13(archivoAlertas));

        servicioConsola.enviarAlerta("El servidor de prestamos alcanzo el 90% de CPU.");
        servicioArchivo.enviarAlerta("El servidor de catalogos esta sin conexion.");
    }
}
