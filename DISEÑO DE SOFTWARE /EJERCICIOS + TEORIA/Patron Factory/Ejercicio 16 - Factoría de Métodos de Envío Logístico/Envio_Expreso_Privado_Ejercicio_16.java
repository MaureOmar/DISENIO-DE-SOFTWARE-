import java.math.BigDecimal;
import java.math.RoundingMode;

//Producto concreto para envio expresso privado.
public class Envio_Expreso_Privado_Ejercicio_16 implements Metodo_Envio_Ejercicio_16 {

    @Override
    public Cotizacion_Envio_Ejercicio_16 cotizar(Destino_Envio_Ejercicio_16 destino) {
        BigDecimal costo = new BigDecimal("1200.00")
                .add(BigDecimal.valueOf(destino.getPesoKilogramos() * 180))
                .add(BigDecimal.valueOf(destino.getDistanciaKilometros() * 15L))
                .setScale(2, RoundingMode.HALF_UP);

        return new Cotizacion_Envio_Ejercicio_16(obtenerNombre(), costo, 2);
    }

    @Override
    public String obtenerNombre() {
        return "Envio expresso privado";
    }
}
