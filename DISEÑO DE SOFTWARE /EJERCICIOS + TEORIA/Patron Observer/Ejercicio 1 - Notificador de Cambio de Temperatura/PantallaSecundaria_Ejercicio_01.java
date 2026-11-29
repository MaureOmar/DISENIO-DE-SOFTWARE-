//Observador concreto: pantalla secundaria de la estacion.
public class PantallaSecundaria_Ejercicio_01 implements Observador_Temperatura_Ejercicio_01 {

    private String ubicacion;

    public PantallaSecundaria_Ejercicio_01(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public void actualizarTemperatura(double temperaturaCelsius) {
        System.out.println("[Pantalla Secundaria " + ubicacion + "] Temperatura actual: "
                + temperaturaCelsius + " C");
    }
}
