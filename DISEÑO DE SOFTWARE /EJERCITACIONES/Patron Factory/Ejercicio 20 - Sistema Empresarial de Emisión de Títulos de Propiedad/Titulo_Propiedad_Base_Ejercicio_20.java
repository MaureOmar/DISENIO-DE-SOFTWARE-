//Base inmutable que arma el contenido y calcula la firma digital.
public abstract class Titulo_Propiedad_Base_Ejercicio_20 implements Titulo_Propiedad_Ejercicio_20 {

    private final Contexto_Titulo_Propiedad_Ejercicio_20 contexto;
    private final String contenido;
    private final String firmaDigital;

    protected Titulo_Propiedad_Base_Ejercicio_20(Contexto_Titulo_Propiedad_Ejercicio_20 contexto,
                                                  String nombreDocumento) {
        this.contexto = contexto;
        this.contenido = construirContenido(contexto, nombreDocumento);
        this.firmaDigital = Generador_Firma_Digital_Ejercicio_20.generar(this.contenido);
    }

    private String construirContenido(Contexto_Titulo_Propiedad_Ejercicio_20 contexto,
                                      String nombreDocumento) {
        return "TITULO DE PROPIEDAD - " + nombreDocumento + "\n"
                + "Jurisdiccion: " + contexto.getJurisdiccion() + "\n"
                + "Propietario: " + contexto.getNombrePropietario() + "\n"
                + "Documento: " + contexto.getDocumentoIdentidad() + "\n"
                + "Inmueble: " + contexto.getDireccionInmueble() + "\n"
                + "Codigo catastral: " + contexto.getCodigoCatastral() + "\n"
                + "Matricula: " + contexto.getNumeroMatricula() + "\n"
                + "Valor comercial: $" + contexto.getValorComercial();
    }

    protected Contexto_Titulo_Propiedad_Ejercicio_20 obtenerContexto() {
        return contexto;
    }

    @Override
    public String obtenerCodigoValidacion() {
        return firmaDigital.substring(0, 16).toUpperCase();
    }

    @Override
    public String obtenerFirmaDigital() {
        return firmaDigital;
    }

    @Override
    public String obtenerContenido() {
        return contenido;
    }

    @Override
    public Jurisdiccion_Notarial_Ejercicio_20 obtenerJurisdiccion() {
        return contexto.getJurisdiccion();
    }
}
