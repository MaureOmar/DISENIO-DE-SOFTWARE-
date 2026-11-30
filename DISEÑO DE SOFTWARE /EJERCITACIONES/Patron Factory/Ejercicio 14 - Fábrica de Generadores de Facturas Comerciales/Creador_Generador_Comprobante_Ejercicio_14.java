//Creador base: el metodo plantilla valida los importes antes de construir el generador.
public abstract class Creador_Generador_Comprobante_Ejercicio_14 {

    public final Generador_Comprobante_Ejercicio_14 crearGenerador(Datos_Factura_Ejercicio_14 datos) {
        if (datos == null || !datos.esValido()) {
            throw new IllegalArgumentException("La factura contiene datos monetarios invalidos.");
        }

        return crearGenerador();
    }

    protected abstract Generador_Comprobante_Ejercicio_14 crearGenerador();
}
