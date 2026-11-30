//Creador concreto para tarjeta de credito.
public class Creador_Pasarela_Tarjeta_Credito_Ejercicio_06 extends Creador_Pasarela_Pago_Ejercicio_06 {

    @Override
    protected double obtenerMontoMinimo() {
        return 1;
    }

    @Override
    protected String obtenerNombre() {
        return "Tarjeta de credito";
    }

    @Override
    protected Pasarela_Pago_Ejercicio_06 crearPasarela() {
        return new Pasarela_Tarjeta_Credito_Ejercicio_06();
    }
}
