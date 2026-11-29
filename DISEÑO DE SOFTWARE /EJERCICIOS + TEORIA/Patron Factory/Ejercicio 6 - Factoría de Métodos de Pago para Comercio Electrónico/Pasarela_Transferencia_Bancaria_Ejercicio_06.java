import java.util.UUID;

//Producto concreto para transferencias bancarias.
public class Pasarela_Transferencia_Bancaria_Ejercicio_06 implements Pasarela_Pago_Ejercicio_06 {

    @Override
    public Comprobante_Pago_Ejercicio_06 cobrar(String identificadorOrden, double monto) {
        System.out.println("Generando transferencia bancaria por $" + monto);
        return new Comprobante_Pago_Ejercicio_06(
                UUID.randomUUID().toString(), identificadorOrden, "Transferencia bancaria", monto, 0, monto);
    }

    @Override
    public String obtenerNombre() {
        return "Transferencia bancaria";
    }
}
