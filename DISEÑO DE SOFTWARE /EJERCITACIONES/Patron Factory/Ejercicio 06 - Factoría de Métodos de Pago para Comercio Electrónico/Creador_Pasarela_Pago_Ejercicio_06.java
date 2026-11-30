//Creador base: valida el monto y luego delegan la construccion del producto.
public abstract class Creador_Pasarela_Pago_Ejercicio_06 {

    public final Pasarela_Pago_Ejercicio_06 crearPasarelaPara(String identificadorOrden, double monto) {
        if (identificadorOrden == null || identificadorOrden.isBlank()) {
            throw new IllegalArgumentException("La orden de compra debe tener un identificador.");
        }

        if (monto < obtenerMontoMinimo()) {
            throw new IllegalArgumentException(
                    "El monto $" + monto + " es menor al minimo de " + obtenerNombre() + ".");
        }

        return crearPasarela();
    }

    protected abstract double obtenerMontoMinimo();

    protected abstract String obtenerNombre();

    protected abstract Pasarela_Pago_Ejercicio_06 crearPasarela();
}
