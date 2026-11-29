import java.util.ArrayList;
import java.util.List;

//Sujeto Observable: un sensor de humo del edificio notifica cuando supera el limite.
public class SensorHumo_Ejercicio_05 {

    private final String identificador;
    private final String ubicacion;
    private final double limiteHumo;
    private final List<Observador_Humo_Ejercicio_05> observadores = new ArrayList<>();
    private double concentracion;

    public SensorHumo_Ejercicio_05(String identificador, String ubicacion, double limiteHumo) {
        this.identificador = identificador;
        this.ubicacion = ubicacion;
        this.limiteHumo = limiteHumo;
        this.concentracion = 0.0;
    }

    //Registra un sistema de seguridad.
    public void registrarObservador(Observador_Humo_Ejercicio_05 observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Sistema de seguridad registrado en el sensor " + identificador);
        }
    }

    //Elimina un sistema de seguridad del sensor.
    public void eliminarObservador(Observador_Humo_Ejercicio_05 observador) {
        if (observadores.remove(observador)) {
            System.out.println("Sistema de seguridad eliminado del sensor " + identificador);
        }
    }

    //Actualiza la concentracion y notifica si supera el limite.
    public void actualizarConcentracion(double nuevaConcentracion) {
        this.concentracion = nuevaConcentracion;
        System.out.println("Sensor " + identificador + " (" + ubicacion + ") midio: "
                + nuevaConcentracion + " ppm");

        if (nuevaConcentracion > limiteHumo) {
            System.out.println("Se supero el limite de " + limiteHumo + " ppm.");
            notificarObservadores();
        }
    }

    //Notifica la deteccion a todos los observadores registrados.
    private void notificarObservadores() {
        for (Observador_Humo_Ejercicio_05 observador : observadores) {
            observador.detectarHumo(concentracion, ubicacion);
        }
    }

    public String getIdentificador() {
        return identificador;
    }

    public double getConcentracion() {
        return concentracion;
    }

    public int getCantidadObservadores() {
        return observadores.size();
    }
}
