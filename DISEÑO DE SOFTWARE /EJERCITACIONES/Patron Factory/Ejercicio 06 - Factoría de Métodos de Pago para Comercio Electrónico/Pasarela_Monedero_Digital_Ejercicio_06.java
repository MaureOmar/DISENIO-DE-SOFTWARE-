import java.util.UUID;

//Producto concreto para pagos con monedero digital.
public class Pasarela_Monedero_Digital_Ejercicio_06 implements Pasarela_Pago_Ejercicio_06 {

    private static final double COMISION = 0.02;

    @Override
    public Comprobante_Pago_Ejercicio_06 cobrar(String identificadorOrden, double monto) {
        double comision = monto * COMISION;
        double total = monto + comision;
        System.out.println("Debitando saldo del monedero digital por $" + monto);
        return new Comprobante_Pago_Ejercicio_06(
                UUID.randomUUID().toString(), identificadorOrden, "Monedero digital", monto, comision, total);
    }

    @Override
    public String obtenerNombre() {
        return "Monedero digital";
    }
}
