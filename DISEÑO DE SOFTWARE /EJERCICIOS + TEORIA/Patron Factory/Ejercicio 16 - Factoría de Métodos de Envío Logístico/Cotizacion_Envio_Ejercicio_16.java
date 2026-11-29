import java.math.BigDecimal;

//Resultado comun de una cotizacion de envio.
public class Cotizacion_Envio_Ejercicio_16 {

    private final String transportista;
    private final BigDecimal costoTotal;
    private final int diasEstimados;

    public Cotizacion_Envio_Ejercicio_16(String transportista, BigDecimal costoTotal, int diasEstimados) {
        this.transportista = transportista;
        this.costoTotal = costoTotal;
        this.diasEstimados = diasEstimados;
    }

    public String getTransportista() {
        return transportista;
    }

    public BigDecimal getCostoTotal() {
        return costoTotal;
    }

    public int getDiasEstimados() {
        return diasEstimados;
    }
}
