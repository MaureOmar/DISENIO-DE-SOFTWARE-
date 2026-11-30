public class Main_Observer_Ejercicio_15 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 15 | OBSERVER | Automatización de Persianas según Sensor de Luz Solar ===");
        Sensor_Luz_Solar_Ejercicio_15 sensor = new Sensor_Luz_Solar_Ejercicio_15("Sala de reuniones", 40.0);

        //Cada actuador decide su propia accion a partir del mismo evento.
        Sistema_Persianas_Ejercicio_15 persianas = new Sistema_Persianas_Ejercicio_15();
        Sistema_Iluminacion_Ejercicio_15 iluminacion = new Sistema_Iluminacion_Ejercicio_15();

        sensor.registrarObservador(persianas);
        sensor.registrarObservador(iluminacion);

        sensor.actualizarIntensidad(85.0);
        sensor.actualizarIntensidad(45.0);
        sensor.actualizarIntensidad(10.0);

        //Un nuevo sistema se integra sin modificar el sensor.
        sensor.registrarObservador(new Sistema_Persianas_Ejercicio_15());
        sensor.actualizarIntensidad(90.0);

        //Un actuador puede deixar de participar.
        sensor.removerObservador(iluminacion);
        sensor.actualizarIntensidad(5.0);

        System.out.println("Apertura final de persianas: " + persianas.getPorcentajeAbertura() + "%");
        System.out.println("Nivel final de luces: " + iluminacion.getNivelLuces() + "%");
    }
}
