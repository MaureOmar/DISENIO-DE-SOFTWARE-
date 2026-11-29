import java.math.BigDecimal;
import java.util.List;

//Datos monetarios que deben ser validados antes de emitir una factura.
public class Datos_Factura_Ejercicio_14 {

    private final String identificador;
    private final List<String> conceptos;
    private final List<BigDecimal> precios;
    private final BigDecimal impuesto;

    public Datos_Factura_Ejercicio_14(String identificador, List<String> conceptos,
                                      List<BigDecimal> precios, BigDecimal impuesto) {
        this.identificador = identificador;
        this.conceptos = List.copyOf(conceptos);
        this.precios = List.copyOf(precios);
        this.impuesto = impuesto;
    }

    public String getIdentificador() {
        return identificador;
    }

    public List<String> getConceptos() {
        return conceptos;
    }

    public List<BigDecimal> getPrecios() {
        return precios;
    }

    public BigDecimal getImpuesto() {
        return impuesto;
    }

    public BigDecimal calcularSubtotal() {
        return precios.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calcularTotal() {
        return calcularSubtotal().add(impuesto);
    }

    public boolean esValido() {
        if (identificador == null || identificador.isBlank()
                || conceptos.isEmpty() || conceptos.size() != precios.size()
                || impuesto == null || impuesto.signum() < 0) {
            return false;
        }

        for (String concepto : conceptos) {
            if (concepto == null || concepto.isBlank()) {
                return false;
            }
        }

        for (BigDecimal precio : precios) {
            if (precio == null || precio.signum() <= 0) {
                return false;
            }
        }

        return true;
    }
}
