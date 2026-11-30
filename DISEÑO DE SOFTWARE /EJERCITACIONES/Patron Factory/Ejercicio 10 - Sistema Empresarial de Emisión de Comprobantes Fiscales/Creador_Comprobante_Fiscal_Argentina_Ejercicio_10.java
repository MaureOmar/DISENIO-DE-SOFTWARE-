//Creador concreto para comprobantes de Argentina.
public class Creador_Comprobante_Fiscal_Argentina_Ejercicio_10
        extends Creador_Comprobante_Fiscal_Ejercicio_10 {

    public Creador_Comprobante_Fiscal_Argentina_Ejercicio_10() {
        super(Jurisdiccion_Fiscal_Ejercicio_10.ARGENTINA);
    }

    @Override
    protected Comprobante_Fiscal_Ejercicio_10 crearComprobanteConcreto(
            Contexto_Comprobante_Fiscal_Ejercicio_10 contexto) {
        return new Comprobante_Fiscal_Argentina_Ejercicio_10(contexto);
    }
}
