//Creador concreto para retiro en sucursal.
public class Creador_Envio_Retiro_Sucursal_Ejercicio_16 extends Creador_Metodo_Envio_Ejercicio_16 {

    @Override
    protected void validarDestino(Destino_Envio_Ejercicio_16 destino) {
        if (destino.getSucursalRetiro() == null || destino.getSucursalRetiro().isBlank()) {
            throw new IllegalArgumentException("El retiro requiere indicar una sucursal.");
        }

        if (destino.getCiudad() == null || destino.getCiudad().isBlank()) {
            throw new IllegalArgumentException("El retiro requiere la ciudad de la sucursal.");
        }
    }

    @Override
    protected Metodo_Envio_Ejercicio_16 crearMetodoEnvio() {
        return new Envio_Retiro_Sucursal_Ejercicio_16();
    }
}
