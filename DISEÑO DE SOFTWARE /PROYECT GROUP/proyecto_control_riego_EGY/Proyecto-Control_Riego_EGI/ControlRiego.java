
import java.util.ArrayList;

public class ControlRiego {

    // Creamos la instancia unica del sistema
    private static ControlRiego instancia;

    // Atributos del sistema
    private double aguaDisponible;
    private double consumoTotal;

    // Lista para almacenar todos los sectores
    private ArrayList<Sector> sectores;

    // Constructor privado
    private ControlRiego() {

        // Inicializamos los atributos
        aguaDisponible = 10000;
        consumoTotal = 0;

        // Inicializamos la lista
        sectores = new ArrayList<>();
    }

    // Metodo para obtener la unica instancia
    public static ControlRiego getInstancia() {

        // Si la instancia no existe, la creamos
        if (instancia == null) {

            instancia = new ControlRiego();
        }

        return instancia;
    }

    // Metodo para agregar sectores a la lista
    public void agregarSector(Sector sector) {

        // Comprobamos que el sector exista
        if (sector != null) {

            sectores.add(sector);

            System.out.println("Sector agregado correctamente.");
            System.out.println("Nombre: " + sector.getNombre());

        } else {

            System.out.println("No se pudo agregar el sector.");
        }
    }

    // Metodo para iniciar todos los riegos
    public void iniciarRiego() {

        // Comprobamos que existan sectores
        if (sectores.isEmpty()) {

            System.out.println("No hay sectores registrados.");

        } else {

            double consumoNecesario = 0;

            // Calculamos el consumo de los sectores que todavia no estan activos
            for (Sector sector : sectores) {

                if (!sector.isEstado()) {

                    consumoNecesario += sector.getConsumo();
                }
            }

            // Comprobamos que haya suficiente agua
            if (consumoNecesario > aguaDisponible) {

                System.out.println("Operacion denegada: Agua insuficiente.");

            } else {

                // Activamos todos los sectores
                for (Sector sector : sectores) {

                    if (!sector.isEstado()) {

                        sector.setEstado(true);
                    }
                }

                System.out.println("\nTodos los riegos fueron iniciados.");

                // Mostramos los sectores activos
                for (Sector sector : sectores) {

                    System.out.println("Sector activo: " + sector.getNombre());
                }
            }
        }
    }

    // Metodo para detener todos los riegos
    public void detenerRiego() {

        boolean haySectoresActivos = false;

        // Recorremos todos los sectores
        for (Sector sector : sectores) {

            // Comprobamos si el sector esta activo
            if (sector.isEstado()) {

                // Desactivamos el sector
                sector.setEstado(false);

                // Actualizamos el consumo total
                consumoTotal += sector.getConsumo();

                // Descontamos el agua utilizada
                aguaDisponible -= sector.getConsumo();

                haySectoresActivos = true;

                System.out.println("Riego detenido: " + sector.getNombre());
            }
        }

        if (haySectoresActivos) {

            System.out.println("\nTodos los riegos fueron detenidos.");

        } else {

            System.out.println("No hay sectores activos para detener.");
        }
    }

    // Metodo para consultar el consumo total
    public void consultarConsumo() {

        System.out.println("\n--- CONSUMO DEL SISTEMA ---");
        System.out.println("Consumo total: " + consumoTotal + " litros");
        System.out.println("Agua disponible: " + aguaDisponible + " litros");
    }
}
