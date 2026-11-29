//Creador base que aplica la validacion notarial obligatoria.
public abstract class Creador_Titulo_Propiedad_Ejercicio_20 {

    public final synchronized Titulo_Propiedad_Ejercicio_20 crearTitulo(
            Contexto_Titulo_Propiedad_Ejercicio_20 contexto) {
        validar(contexto);
        return crearProducto(contexto);
    }

    private void validar(Contexto_Titulo_Propiedad_Ejercicio_20 contexto) {
        if (contexto == null) {
            throw new IllegalArgumentException("El contexto del titulo no puede ser nulo.");
        }

        if (contexto.getJurisdiccion() == null) {
            throw new IllegalArgumentException("La jurisdiccion notarial es obligatoria.");
        }

        if (contexto.getNombrePropietario() == null
                || contexto.getNombrePropietario().trim().length() < 3
                || contieneCaracteresInvalidos(contexto.getNombrePropietario())) {
            throw new IllegalArgumentException("El nombre del propietario no es valido.");
        }

        if (contexto.getDocumentoIdentidad() == null
                || !contexto.getDocumentoIdentidad().matches("\\d{6,12}")) {
            throw new IllegalArgumentException("El documento de identidad debe contener entre 6 y 12 digitos.");
        }

        if (contexto.getCodigoCatastral() == null
                || !contexto.getCodigoCatastral().matches("[A-Z0-9-]{10,20}")) {
            throw new IllegalArgumentException("El codigo catastral no cumple el formato requerido.");
        }

        if (contexto.getNumeroMatricula() == null
                || !contexto.getNumeroMatricula().matches("[A-Z]{2}-\\d{3,6}")) {
            throw new IllegalArgumentException("El numero de matricula no cumple el formato requerido.");
        }

        if (contexto.getDireccionInmueble() == null
                || contexto.getDireccionInmueble().trim().length() < 8
                || contieneCaracteresInvalidos(contexto.getDireccionInmueble())) {
            throw new IllegalArgumentException("La direccion del inmueble no es valida.");
        }

        if (contexto.getValorComercial() <= 0) {
            throw new IllegalArgumentException("El valor comercial debe ser mayor a cero.");
        }
    }

    private boolean contieneCaracteresInvalidos(String texto) {
        return texto.contains(";") || texto.contains("--") || texto.contains("<") || texto.contains(">");
    }

    protected abstract Titulo_Propiedad_Ejercicio_20 crearProducto(
            Contexto_Titulo_Propiedad_Ejercicio_20 contexto);
}
