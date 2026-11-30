//Creador concreto que define los atributos y el arma inicial del arquero.
public class Creador_Personaje_Arquero_Ejercicio_05 extends Creador_Personaje_Ejercicio_05 {

    @Override
    public Personaje_Ejercicio_05 crearPersonaje(String nombre) {
        return new Personaje_Arquero_Ejercicio_05(nombre, 90, 35, 15, "Arco de madera");
    }
}
