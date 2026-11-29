//Creador concreto para correo postal tradicional.
public class Creador_Envio_Correo_Postal_Ejercicio_16 extends Creador_Metodo_Envio_Ejercicio_16 {

    @Override
    protected void validarDestino(Destino_Envio_Ejercicio_16 destino) {
        if (destino.getPesoKilogramos() <= 0 || destino.getDistanciaKilometros() < 0) {
            throw new IllegalArgumentException("Peso y distancia requeridos para correo postal.");
        }

        if (destino.getProvincia() == null || destino.getProvincia().isBlank()
                || destino.getCiudad() == null || destino.getCiudad().isBlank()) {
            throw new IllegalArgumentException("Correo postal requiere provincia y ciudad.");
        }
    }

    @Override
    protected Metodo_Envio_Ejercicio_16 crearMetodoEnvio() {
        return new Envio_Correo_Postal_Ejercicio_16();
    }
}
