import java.math.BigDecimal;
import java.util.List;
import java.util.regex.Pattern;

//Creador base seguro: valida completamente el contexto antes de construir el documento.
public abstract class Creador_Comprobante_Fiscal_Ejercicio_10 {

    private static final Pattern IDENTIFICACION_VALIDA = Pattern.compile("[A-Za-z0-9]{6,20}");
    private static final Pattern MONEDA_VALIDA = Pattern.compile("[A-Z]{3}");

    private final Jurisdiccion_Fiscal_Ejercicio_10 jurisdiccion;

    protected Creador_Comprobante_Fiscal_Ejercicio_10(Jurisdiccion_Fiscal_Ejercicio_10 jurisdiccion) {
        this.jurisdiccion = jurisdiccion;
    }

    public final synchronized Comprobante_Fiscal_Ejercicio_10 crearComprobante(
            Contexto_Comprobante_Fiscal_Ejercicio_10 contexto) {
        validarContexto(contexto);

        if (contexto.getJurisdiccion() != jurisdiccion) {
            throw new IllegalArgumentException("La solicitud no pertenece a la jurisdiccion de la factoria.");
        }

        return crearComprobanteConcreto(contexto);
    }

    protected abstract Comprobante_Fiscal_Ejercicio_10 crearComprobanteConcreto(
            Contexto_Comprobante_Fiscal_Ejercicio_10 contexto);

    private void validarContexto(Contexto_Comprobante_Fiscal_Ejercicio_10 contexto) {
        if (contexto == null || contexto.getJurisdiccion() == null) {
            throw new IllegalArgumentException("El contexto fiscal es obligatorio.");
        }

        if (contexto.getIdentificacionFiscal() == null
                || !IDENTIFICACION_VALIDA.matcher(contexto.getIdentificacionFiscal()).matches()) {
            throw new IllegalArgumentException("La identificacion fiscal contiene caracteres invalidos.");
        }

        if (contexto.getRazonSocial() == null || contexto.getRazonSocial().isBlank()
                || contieneCaracteresInvalidos(contexto.getRazonSocial())) {
            throw new IllegalArgumentException("La razon social es obligatoria o contiene caracteres invalidos.");
        }

        BigDecimal monto = contexto.getMonto();
        if (monto == null || monto.signum() <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }

        if (contexto.getMoneda() == null
                || !MONEDA_VALIDA.matcher(contexto.getMoneda()).matches()) {
            throw new IllegalArgumentException("La moneda debe utilizar un codigo de tres letras.");
        }

        List<String> conceptos = contexto.getConceptos();
        if (conceptos.isEmpty()) {
            throw new IllegalArgumentException("Debe existir al menos un concepto fiscal.");
        }

        for (String concepto : conceptos) {
            if (concepto == null || concepto.isBlank() || contieneCaracteresInvalidos(concepto)) {
                throw new IllegalArgumentException("Los conceptos fiscales no pueden contener datos invalidos.");
            }
        }
    }

    private boolean contieneCaracteresInvalidos(String texto) {
        return texto.contains("<") || texto.contains(">") || texto.contains("&")
                || texto.contains("\"") || texto.contains("'");
    }
}
