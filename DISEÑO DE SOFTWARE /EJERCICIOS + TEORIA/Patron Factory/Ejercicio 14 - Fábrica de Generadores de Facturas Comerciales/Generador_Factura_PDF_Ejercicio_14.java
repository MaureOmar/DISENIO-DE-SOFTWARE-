import java.math.BigDecimal;

//Producto concreto que simula una factura PDF detallada.
public class Generador_Factura_PDF_Ejercicio_14 implements Generador_Comprobante_Ejercicio_14 {

    @Override
    public void emitir(Datos_Factura_Ejercicio_14 datos) {
        System.out.println("FACTURA PDF " + datos.getIdentificador());
        System.out.println("------------------------------");

        for (int i = 0; i < datos.getConceptos().size(); i++) {
            System.out.println(datos.getConceptos().get(i) + ": $" + datos.getPrecios().get(i));
        }

        System.out.println("Subtotal: $" + datos.calcularSubtotal());
        System.out.println("Impuestos: $" + datos.getImpuesto());
        System.out.println("Total: $" + datos.calcularTotal());
    }

    @Override
    public String obtenerFormato() {
        return "Factura PDF";
    }
}
