//Creador concreto para facturas PDF.
public class Creador_Generador_Factura_PDF_Ejercicio_14 extends Creador_Generador_Comprobante_Ejercicio_14 {

    @Override
    protected Generador_Comprobante_Ejercicio_14 crearGenerador() {
        return new Generador_Factura_PDF_Ejercicio_14();
    }
}
