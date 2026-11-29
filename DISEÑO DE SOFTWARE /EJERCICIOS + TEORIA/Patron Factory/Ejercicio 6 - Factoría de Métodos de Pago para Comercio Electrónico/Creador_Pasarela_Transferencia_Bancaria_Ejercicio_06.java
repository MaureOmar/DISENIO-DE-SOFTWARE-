//Creador concreto para transferencia bancaria.
public class Creador_Pasarela_Transferencia_Bancaria_Ejercicio_06 extends Creador_Pasarela_Pago_Ejercicio_06 {

    @Override
    protected double obtenerMontoMinimo() {
        return 500;
    }

    @Override
    protected String obtenerNombre() {
        return "Transferencia bancaria";
    }

    @Override
    protected Pasarela_Pago_Ejercicio_06 crearPasarela() {
        return new Pasarela_Transferencia_Bancaria_Ejercicio_06();
    }
}
