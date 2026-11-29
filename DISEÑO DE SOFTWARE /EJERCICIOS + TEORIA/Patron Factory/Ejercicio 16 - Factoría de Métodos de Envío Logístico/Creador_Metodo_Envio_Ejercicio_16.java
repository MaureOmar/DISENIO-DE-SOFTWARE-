//Creador base: valida el destino y despues construye el metodo de envio.
public abstract class Creador_Metodo_Envio_Ejercicio_16 {

    public final Metodo_Envio_Ejercicio_16 crearParaDestino(Destino_Envio_Ejercicio_16 destino) {
        if (destino == null) {
            throw new IllegalArgumentException("El destino de la orden es obligatorio.");
        }

        validarDestino(destino);
        return crearMetodoEnvio();
    }

    protected abstract void validarDestino(Destino_Envio_Ejercicio_16 destino);

    protected abstract Metodo_Envio_Ejercicio_16 crearMetodoEnvio();
}
