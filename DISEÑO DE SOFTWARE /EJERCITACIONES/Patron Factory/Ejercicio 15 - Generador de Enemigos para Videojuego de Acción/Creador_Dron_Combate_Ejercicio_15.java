//Creador concreto que define los atributos del dron de combate.
public class Creador_Dron_Combate_Ejercicio_15 extends Creador_Enemigo_Ejercicio_15 {

    @Override
    public Enemigo_Ejercicio_15 crearEnemigo(String nombre) {
        return new Dron_Combate_Ejercicio_15(nombre, 70, 22, 7.0, "Vuelo lateral y ataque a distancia");
    }
}
