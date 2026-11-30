//Contexto inmutable con los datos de la operacion que deben validarse.
public class Contexto_Titulo_Propiedad_Ejercicio_20 {

    private final String nombrePropietario;
    private final String documentoIdentidad;
    private final String direccionInmueble;
    private final String codigoCatastral;
    private final String numeroMatricula;
    private final long valorComercial;
    private final Jurisdiccion_Notarial_Ejercicio_20 jurisdiccion;

    public Contexto_Titulo_Propiedad_Ejercicio_20(String nombrePropietario, String documentoIdentidad,
                                                   String direccionInmueble, String codigoCatastral,
                                                   String numeroMatricula, long valorComercial,
                                                   Jurisdiccion_Notarial_Ejercicio_20 jurisdiccion) {
        this.nombrePropietario = nombrePropietario;
        this.documentoIdentidad = documentoIdentidad;
        this.direccionInmueble = direccionInmueble;
        this.codigoCatastral = codigoCatastral;
        this.numeroMatricula = numeroMatricula;
        this.valorComercial = valorComercial;
        this.jurisdiccion = jurisdiccion;
    }

    public String getNombrePropietario() {
        return nombrePropietario;
    }

    public String getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public String getDireccionInmueble() {
        return direccionInmueble;
    }

    public String getCodigoCatastral() {
        return codigoCatastral;
    }

    public String getNumeroMatricula() {
        return numeroMatricula;
    }

    public long getValorComercial() {
        return valorComercial;
    }

    public Jurisdiccion_Notarial_Ejercicio_20 getJurisdiccion() {
        return jurisdiccion;
    }
}
