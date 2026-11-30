//Creador concreto para comprobantes de Mexico.
public class Creador_Comprobante_Fiscal_Mexico_Ejercicio_10
        extends Creador_Comprobante_Fiscal_Ejercicio_10 {

    public Creador_Comprobante_Fiscal_Mexico_Ejercicio_10() {
        super(Jurisdiccion_Fiscal_Ejercicio_10.MEXICO);
    }

    @Override
    protected Comprobante_Fiscal_Ejercicio_10 crearComprobanteConcreto(
            Contexto_Comprobante_Fiscal_Ejercicio_10 contexto) {
        return new Comprobante_Fiscal_Mexico_Ejercicio_10(contexto);
    }
}
