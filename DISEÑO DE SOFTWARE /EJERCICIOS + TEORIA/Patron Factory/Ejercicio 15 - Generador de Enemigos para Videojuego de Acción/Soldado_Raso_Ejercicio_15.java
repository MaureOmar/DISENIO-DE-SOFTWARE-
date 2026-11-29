//Producto concreto para el soldado raso.
public class Soldado_Raso_Ejercicio_15 implements Enemigo_Ejercicio_15 {

    private final String nombre;
    private final int salud;
    private final int danioAtaque;
    private final double velocidad;
    private final String comportamientoTactico;

    public Soldado_Raso_Ejercicio_15(String nombre, int salud, int danioAtaque,
                                    double velocidad, String comportamientoTactico) {
        this.nombre = nombre;
        this.salud = salud;
        this.danioAtaque = danioAtaque;
        this.velocidad = velocidad;
        this.comportamientoTactico = comportamientoTactico;
    }

    @Override
    public String obtenerNombre() {
        return nombre;
    }

    @Override
    public int obtenerSalud() {
        return salud;
    }

    @Override
    public int obtenerDanioAtaque() {
        return danioAtaque;
    }

    @Override
    public double obtenerVelocidad() {
        return velocidad;
    }

    @Override
    public String obtenerComportamientoTactico() {
        return comportamientoTactico;
    }

    @Override
    public void actuar() {
        System.out.println(nombre + " avanza hacia el jugador y dispara.");
    }
}
