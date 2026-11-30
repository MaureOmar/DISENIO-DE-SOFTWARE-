import java.util.ArrayList;
import java.util.List;

//Sujeto Observable: el sensor de luz solar notifica los cambios de intensidad.
public class Sensor_Luz_Solar_Ejercicio_15 {

    private final String ubicacion;
    private final List<Observador_Luz_Ejercicio_15> observadores = new ArrayList<>();
    private double intensidadLuz;

    public Sensor_Luz_Solar_Ejercicio_15(String ubicacion, double intensidadInicial) {
        this.ubicacion = ubicacion;
        this.intensidadLuz = intensidadInicial;
    }

    //Registra un actuador del edificio.
    public void registrarObservador(Observador_Luz_Ejercicio_15 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Actuador registrado en el sensor de " + ubicacion);
        }
    }

    //Elimina un actuador del sensor.
    public void removerObservador(Observador_Luz_Ejercicio_15 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Actuador eliminado del sensor de " + ubicacion);
        }
    }

    //Actualiza la intensidad de luz y notifica a todos los actuadores.
    public void actualizarIntensidad(double nuevaIntensidad) {
        this.intensidadLuz = nuevaIntensidad;
        System.out.println("Sensor de " + ubicacion + " midio una intensidad de " + nuevaIntensidad + "%");

        for (Observador_Luz_Ejercicio_15 observador : observadores) {
            observador.intensidadLuzCambiada(intensidadLuz);
        }
    }

    public double getIntensidadLuz() {
        return intensidadLuz;
    }
}
