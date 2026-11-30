
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Obtenemos la unica instancia del sistema
        ControlRiego sistema = ControlRiego.getInstancia();

        int opcion;

        do {

            System.out.println("\n===== SISTEMA DE RIEGO =====");
            System.out.println("1. Crear sector");
            System.out.println("2. Iniciar riego");
            System.out.println("3. Detener riego");
            System.out.println("4. Consultar consumo");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:

                    // Solicitamos los datos para crear un sector
                    System.out.println("\n--- CREAR SECTOR ---");

                    System.out.print("Ingrese el nombre del sector: ");
                    String nombre = teclado.nextLine();

                    System.out.print("Ingrese el consumo de agua: ");
                    double consumo = teclado.nextDouble();

                    // Creamos el objeto Sector
                    Sector sector = new Sector(nombre, consumo);

                    // Guardamos el sector en la lista del sistema
                    sistema.agregarSector(sector);

                    break;

                case 2:

                    // Iniciamos todos los sectores registrados
                    sistema.iniciarRiego();

                    break;

                case 3:

                    // Detenemos todos los sectores activos
                    sistema.detenerRiego();

                    break;

                case 4:

                    // Consultamos el consumo del sistema
                    sistema.consultarConsumo();

                    break;

                case 5:

                    System.out.println("Saliendo del sistema...");

                    break;

                default:

                    System.out.println("Opcion incorrecta.");

                    break;
            }

        } while (opcion != 5);

        teclado.close();
    }
}
