//Creador concreto para envio expresso privado.
public class Creador_Envio_Expreso_Privado_Ejercicio_16 extends Creador_Metodo_Envio_Ejercicio_16 {

    @Override
    protected void validarDestino(Destino_Envio_Ejercicio_16 destino) {
        if (destino.getPesoKilogramos() <= 0 || destino.getDistanciaKilometros() <= 0) {
            throw new IllegalArgumentException("El envio expresso requiere peso y distancia positivos.");
        }

        if (destino.getCodigoPostal() == null || !destino.getCodigoPostal().matches("[0-9]{4,8}")) {
            throw new IllegalArgumentException("El envio expresso requiere un codigo postal valido.");
        }

        if ("INTERNACIONAL".equalsIgnoreCase(destino.getProvincia())) {
            throw new IllegalArgumentException("Este transportista no permite destinos internacionales.");
        }
    }

    @Override
    protected Metodo_Envio_Ejercicio_16 crearMetodoEnvio() {
        return new Envio_Expreso_Privado_Ejercicio_16();
    }
}
