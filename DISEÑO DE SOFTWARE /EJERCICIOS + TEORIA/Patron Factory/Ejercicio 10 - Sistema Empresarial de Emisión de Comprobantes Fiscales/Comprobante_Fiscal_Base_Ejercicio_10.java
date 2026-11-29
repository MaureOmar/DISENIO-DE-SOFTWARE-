import java.util.UUID;

//Base inmutable que construye el XML y el sello digital una vez validado el contexto.
public abstract class Comprobante_Fiscal_Base_Ejercicio_10 implements Comprobante_Fiscal_Ejercicio_10 {

    private final Jurisdiccion_Fiscal_Ejercicio_10 jurisdiccion;
    private final String codigoAutorizacion;
    private final String xml;
    private final String selloDigital;

    protected Comprobante_Fiscal_Base_Ejercicio_10(Contexto_Comprobante_Fiscal_Ejercicio_10 contexto,
                                                  String prefijoAutorizacion, String codigoPais) {
        this.jurisdiccion = contexto.getJurisdiccion();
        this.codigoAutorizacion = prefijoAutorizacion + "-" + UUID.randomUUID();
        this.xml = construirXml(contexto, codigoPais);
        this.selloDigital = Generador_Sello_Digital_Ejercicio_10.generarSelloDigital(xml);
    }

    private String construirXml(Contexto_Comprobante_Fiscal_Ejercicio_10 contexto, String codigoPais) {
        String conceptos = String.join(",", contexto.getConceptos());
        return "<comprobante jurisdiction=\"" + codigoPais + "\">"
                + "<identificacion>" + Generador_Sello_Digital_Ejercicio_10.escaparXml(
                        contexto.getIdentificacionFiscal()) + "</identificacion>"
                + "<razonSocial>" + Generador_Sello_Digital_Ejercicio_10.escaparXml(
                        contexto.getRazonSocial()) + "</razonSocial>"
                + "<monto>" + contexto.getMonto() + "</monto>"
                + "<moneda>" + Generador_Sello_Digital_Ejercicio_10.escaparXml(
                        contexto.getMoneda()) + "</moneda>"
                + "<conceptos>" + Generador_Sello_Digital_Ejercicio_10.escaparXml(conceptos) + "</conceptos>"
                + "</comprobante>";
    }

    @Override
    public Jurisdiccion_Fiscal_Ejercicio_10 obtenerJurisdiccion() {
        return jurisdiccion;
    }

    @Override
    public String obtenerCodigoAutorizacion() {
        return codigoAutorizacion;
    }

    @Override
    public String obtenerSelloDigital() {
        return selloDigital;
    }

    @Override
    public String obtenerXml() {
        return xml;
    }

    @Override
    public boolean estaValidado() {
        return codigoAutorizacion != null && !codigoAutorizacion.isBlank()
                && selloDigital != null && selloDigital.length() == 64;
    }
}
