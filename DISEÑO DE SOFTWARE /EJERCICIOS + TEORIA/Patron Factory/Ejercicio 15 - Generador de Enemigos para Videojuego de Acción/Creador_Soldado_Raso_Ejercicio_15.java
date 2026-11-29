//Creador concreto que define los atributos del soldado raso.
public class Creador_Soldado_Raso_Ejercicio_15 extends Creador_Enemigo_Ejercicio_15 {

    @Override
    public Enemigo_Ejercicio_15 crearEnemigo(String nombre) {
        return new Soldado_Raso_Ejercicio_15(nombre, 100, 15, 3.5, "Avance frontal y cobertura cercana");
    }
}
