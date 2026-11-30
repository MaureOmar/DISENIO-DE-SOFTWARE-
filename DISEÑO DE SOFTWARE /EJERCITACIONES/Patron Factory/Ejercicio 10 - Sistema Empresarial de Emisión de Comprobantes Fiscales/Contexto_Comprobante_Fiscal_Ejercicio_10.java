import java.math.BigDecimal;
import java.util.List;

//Contexto inmutable con los datos obligatorios de una solicitud fiscal.
public class Contexto_Comprobante_Fiscal_Ejercicio_10 {

    private final Jurisdiccion_Fiscal_Ejercicio_10 jurisdiccion;
    private final String identificacionFiscal;
    private final String razonSocial;
    private final BigDecimal monto;
    private final String moneda;
    private final List<String> conceptos;

    public Contexto_Comprobante_Fiscal_Ejercicio_10(Jurisdiccion_Fiscal_Ejercicio_10 jurisdiccion,
                                                   String identificacionFiscal, String razonSocial,
                                                   BigDecimal monto, String moneda, List<String> conceptos) {
        this.jurisdiccion = jurisdiccion;
        this.identificacionFiscal = identificacionFiscal;
        this.razonSocial = razonSocial;
        this.monto = monto;
        this.moneda = moneda;
        this.conceptos = List.copyOf(conceptos);
    }

    public Jurisdiccion_Fiscal_Ejercicio_10 getJurisdiccion() {
        return jurisdiccion;
    }

    public String getIdentificacionFiscal() {
        return identificacionFiscal;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public String getMoneda() {
        return moneda;
    }

    public List<String> getConceptos() {
        return conceptos;
    }
}
