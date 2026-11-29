import java.math.BigDecimal;

//Producto concreto para retiro en sucursal.
public class Envio_Retiro_Sucursal_Ejercicio_16 implements Metodo_Envio_Ejercicio_16 {

    @Override
    public Cotizacion_Envio_Ejercicio_16 cotizar(Destino_Envio_Ejercicio_16 destino) {
        return new Cotizacion_Envio_Ejercicio_16(obtenerNombre(), BigDecimal.ZERO.setScale(2), 1);
    }

    @Override
    public String obtenerNombre() {
        return "Retiro en sucursal";
    }
}
