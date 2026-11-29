import java.util.ArrayList;
import java.util.List;

//Sujeto Observable: guarda la temperatura y avisa a todas las pantallas suscritas.
public class EstacionMeteorologica_Ejercicio_01 {

    //Coleccion generica de observadores registrados.
    private final List<Observador_Temperatura_Ejercicio_01> observadores = new ArrayList<>();
    private double temperaturaCelsius;

    public EstacionMeteorologica_Ejercicio_01(double temperaturaInicial) {
        this.temperaturaCelsius = temperaturaInicial;
    }

    //Permite suscribir una nueva pantalla.
    public void suscribir(Observador_Temperatura_Ejercicio_01 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Pantalla suscrita a la estacion meteorologica.");
        }
    }

    //Permite quitar una pantalla de la lista de observadores.
    public void desuscribir(Observador_Temperatura_Ejercicio_01 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Pantalla desuscrita de la estacion meteorologica.");
        }
    }

    //Cambia el estado y notifica el cambio a todos los observadores.
    public void actualizarTemperatura(double nuevaTemperatura) {
        this.temperaturaCelsius = nuevaTemperatura;
        System.out.println("La estacion meteorologica registra " + nuevaTemperatura + " grados Celsius.");
        notificarObservadores();
    }

    //Notifica a cada observador usando la interfaz comun.
    private void notificarObservadores() {
        for (Observador_Temperatura_Ejercicio_01 observador : observadores) {
            observador.actualizarTemperatura(temperaturaCelsius);
        }
    }

    public double getTemperaturaCelsius() {
        return temperaturaCelsius;
    }

    public int getCantidadObservadores() {
        return observadores.size();
    }
}
