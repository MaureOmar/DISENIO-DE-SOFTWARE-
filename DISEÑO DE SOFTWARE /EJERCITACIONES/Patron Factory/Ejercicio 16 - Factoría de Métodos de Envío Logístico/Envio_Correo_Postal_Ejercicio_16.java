import java.math.BigDecimal;
import java.math.RoundingMode;

//Producto concreto para correo postal tradicional.
public class Envio_Correo_Postal_Ejercicio_16 implements Metodo_Envio_Ejercicio_16 {

    @Override
    public Cotizacion_Envio_Ejercicio_16 cotizar(Destino_Envio_Ejercicio_16 destino) {
        BigDecimal costo = new BigDecimal("500.00")
                .add(BigDecimal.valueOf(destino.getPesoKilogramos() * 120))
                .add(BigDecimal.valueOf(destino.getDistanciaKilometros() * 8L))
                .setScale(2, RoundingMode.HALF_UP);

        int dias = destino.getDistanciaKilometros() > 500 ? 8 : 4;
        return new Cotizacion_Envio_Ejercicio_16(obtenerNombre(), costo, dias);
    }

    @Override
    public String obtenerNombre() {
        return "Correo postal tradicional";
    }
}
