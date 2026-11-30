//Creador concreto que define los atributos y el arma inicial del guerrero.
public class Creador_Personaje_Guerrero_Ejercicio_05 extends Creador_Personaje_Ejercicio_05 {

    @Override
    public Personaje_Ejercicio_05 crearPersonaje(String nombre) {
        return new Personaje_Guerrero_Ejercicio_05(nombre, 120, 30, 20, "Espada de acero");
    }
}
