//Producto comun para los comprobantes fiscales de distintas jurisdicciones.
public interface Comprobante_Fiscal_Ejercicio_10 {

    Jurisdiccion_Fiscal_Ejercicio_10 obtenerJurisdiccion();

    String obtenerCodigoAutorizacion();

    String obtenerSelloDigital();

    String obtenerXml();

    boolean estaValidado();
}
