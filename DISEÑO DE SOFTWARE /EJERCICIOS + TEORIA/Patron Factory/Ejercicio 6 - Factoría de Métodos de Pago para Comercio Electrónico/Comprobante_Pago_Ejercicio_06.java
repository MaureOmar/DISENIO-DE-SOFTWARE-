//Comprobante comun generado por las distintas pasarelas.
public class Comprobante_Pago_Ejercicio_06 {

    private final String identificadorTransaccion;
    private final String identificadorOrden;
    private final String pasarela;
    private final double monto;
    private final double comision;
    private final double total;

    public Comprobante_Pago_Ejercicio_06(String identificadorTransaccion, String identificadorOrden,
                                         String pasarela, double monto, double comision, double total) {
        this.identificadorTransaccion = identificadorTransaccion;
        this.identificadorOrden = identificadorOrden;
        this.pasarela = pasarela;
        this.monto = monto;
        this.comision = comision;
        this.total = total;
    }

    public String getIdentificadorTransaccion() {
        return identificadorTransaccion;
    }

    public String getIdentificadorOrden() {
        return identificadorOrden;
    }

    public String getPasarela() {
        return pasarela;
    }

    public double getMonto() {
        return monto;
    }

    public double getComision() {
        return comision;
    }

    public double getTotal() {
        return total;
    }
}
