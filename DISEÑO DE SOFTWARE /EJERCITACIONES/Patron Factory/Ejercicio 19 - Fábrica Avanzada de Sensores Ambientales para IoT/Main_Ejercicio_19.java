import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main_Ejercicio_19 {

    public static void main(String[] args) throws Exception {
    System.out.println("=== EJERCICIO 19 | FACTORY METHOD | Fábrica Avanzada de Sensores Ambientales para IoT ===");
        Metricas_Sensores_Ejercicio_19 metricas = new Metricas_Sensores_Ejercicio_19();
        Registro_Factorias_Sensores_Ejercicio_19 registro = new Registro_Factorias_Sensores_Ejercicio_19(metricas);

        //Las factorias pueden registrarse en tiempo de ejecucion.
        registro.registrarFactoria("ModBus", new Creador_Sensor_ModBus_Ejercicio_19());
        registro.registrarFactoria("I2C", new Creador_Sensor_I2C_Ejercicio_19());
        registro.registrarFactoria("SPI", new Creador_Sensor_SPI_Ejercicio_19());

        Configuracion_Sensor_Ejercicio_19 configuracionModBus = new Configuracion_Sensor_Ejercicio_19(
                "ModBus", "502", "0x0016", 9600);
        Configuracion_Sensor_Ejercicio_19 configuracionI2C = new Configuracion_Sensor_Ejercicio_19(
                "I2C", "GPIO-3", "0x0040", 400000);
        Configuracion_Sensor_Ejercicio_19 configuracionSPI = new Configuracion_Sensor_Ejercicio_19(
                "SPI", "SPI-1", "0x0020", 1000000);

        Sensor_Ambiental_Ejercicio_19 sensorModBus = registro.crearSensor("ModBus", configuracionModBus);
        Sensor_Ambiental_Ejercicio_19 sensorI2C = registro.crearSensor("I2C", configuracionI2C);
        Sensor_Ambiental_Ejercicio_19 sensorSPI = registro.crearSensor("SPI", configuracionSPI);

        System.out.println("ModBus: " + sensorModBus.leerValor());
        System.out.println("I2C: " + sensorI2C.leerValor());
        System.out.println("SPI: " + sensorSPI.leerValor());

        //Simulamos lecturas concurrentes utilizando el registro central.
        ExecutorService executor = Executors.newFixedThreadPool(6);
        List<Future<String>> resultados = new ArrayList<>();

        for (int i = 0; i < 12; i++) {
            resultados.add(executor.submit(() -> {
                Sensor_Ambiental_Ejercicio_19 sensor = registro.crearSensor("ModBus", configuracionModBus);
                double valor = sensor.leerValor();
                sensor.cerrar();
                return sensor.obtenerEstado() + ":" + valor;
            }));
        }

        int lecturasCompletadas = 0;
        for (Future<String> resultado : resultados) {
            resultado.get();
            lecturasCompletadas++;
        }

        executor.shutdown();
        System.out.println("Lecturas concurrentes completadas: " + lecturasCompletadas);
        System.out.println("Factorias registradas: " + registro.obtenerCantidadFactorias());
        System.out.println("Protocolos con metricas: " + metricas.obtenerCantidadProtocolos());

        try {
            registro.crearSensor("I2C", new Configuracion_Sensor_Ejercicio_19(
                    "I2C", "puerto-invalido", "0x0040", 400000));
        } catch (Excepcion_Hardware_Ejercicio_19 excepcion) {
            System.out.println("Error controlado: " + excepcion.getMessage());
        }
    }
}
