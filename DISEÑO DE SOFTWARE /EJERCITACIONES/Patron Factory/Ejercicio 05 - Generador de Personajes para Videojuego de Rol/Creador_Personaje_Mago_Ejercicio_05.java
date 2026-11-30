//Creador concreto que define los atributos y el arma inicial del mago.
public class Creador_Personaje_Mago_Ejercicio_05 extends Creador_Personaje_Ejercicio_05 {

    @Override
    public Personaje_Ejercicio_05 crearPersonaje(String nombre) {
        return new Personaje_Mago_Ejercicio_05(nombre, 80, 45, 10, "Baston magico");
    }
}
