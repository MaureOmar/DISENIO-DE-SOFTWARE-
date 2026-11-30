//Creador concreto para monedero digital.
public class Creador_Pasarela_Monedero_Digital_Ejercicio_06 extends Creador_Pasarela_Pago_Ejercicio_06 {

    @Override
    protected double obtenerMontoMinimo() {
        return 10;
    }

    @Override
    protected String obtenerNombre() {
        return "Monedero digital";
    }

    @Override
    protected Pasarela_Pago_Ejercicio_06 crearPasarela() {
        return new Pasarela_Monedero_Digital_Ejercicio_06();
    }
}
