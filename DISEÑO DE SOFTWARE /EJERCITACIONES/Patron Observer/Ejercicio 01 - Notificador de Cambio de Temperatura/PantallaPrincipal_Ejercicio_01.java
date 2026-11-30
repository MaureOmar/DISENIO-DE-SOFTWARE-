//Observador concreto: pantalla principal de la estacion.
public class PantallaPrincipal_Ejercicio_01 implements Observador_Temperatura_Ejercicio_01 {

    private String nombre;

    public PantallaPrincipal_Ejercicio_01(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizarTemperatura(double temperaturaCelsius) {
        System.out.println("[Pantalla Principal " + nombre + "] Temperatura actual: "
                + temperaturaCelsius + " C");
    }
}
