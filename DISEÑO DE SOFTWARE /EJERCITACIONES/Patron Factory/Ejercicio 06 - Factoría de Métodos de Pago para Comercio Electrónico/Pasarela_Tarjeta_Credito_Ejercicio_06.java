import java.util.UUID;

//Producto concreto para pagos con tarjeta de credito.
public class Pasarela_Tarjeta_Credito_Ejercicio_06 implements Pasarela_Pago_Ejercicio_06 {

    private static final double COMISION = 0.10;

    @Override
    public Comprobante_Pago_Ejercicio_06 cobrar(String identificadorOrden, double monto) {
        double comision = monto * COMISION;
        double total = monto + comision;
        System.out.println("Procesando tarjeta de credito por $" + monto);
        return new Comprobante_Pago_Ejercicio_06(
                UUID.randomUUID().toString(), identificadorOrden, "Tarjeta de credito", monto, comision, total);
    }

    @Override
    public String obtenerNombre() {
        return "Tarjeta de credito";
    }
}
