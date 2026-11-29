//Creador concreto para alertas por consola.
public class Creador_Alerta_Consola_Ejercicio_13 extends Creador_Alerta_Ejercicio_13 {

    @Override
    public Alerta_Ejercicio_13 crearAlerta() {
        return new Alerta_Consola_Ejercicio_13();
    }
}
