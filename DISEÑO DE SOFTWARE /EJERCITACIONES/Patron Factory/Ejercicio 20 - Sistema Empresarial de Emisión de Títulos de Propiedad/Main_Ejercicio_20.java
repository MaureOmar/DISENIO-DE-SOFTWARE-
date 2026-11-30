public class Main_Ejercicio_20 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 20 | FACTORY METHOD | Sistema Empresarial de Emisión de Títulos de Propiedad ===");
        Contexto_Titulo_Propiedad_Ejercicio_20 contextoValido = new Contexto_Titulo_Propiedad_Ejercicio_20(
                "Omar Andres Torres",
                "25457896",
                "Calle San Martin 1234, Mendoza",
                "SEC-MZA-004512",
                "RP-104532",
                185_000_000L,
                Jurisdiccion_Notarial_Ejercicio_20.NOTARIO_PUBLICO_MENDOZA);

        Creador_Titulo_Propiedad_Ejercicio_20 creadorRegistral =
                new Creador_Titulo_Registral_Ejercicio_20();
        Creador_Titulo_Propiedad_Ejercicio_20 creadorCertificado =
                new Creador_Titulo_Certificado_Ejercicio_20();

        Titulo_Propiedad_Ejercicio_20 tituloRegistral = creadorRegistral.crearTitulo(contextoValido);
        Titulo_Propiedad_Ejercicio_20 tituloCertificado = creadorCertificado.crearTitulo(contextoValido);

        System.out.println(tituloRegistral.obtenerContenido());
        System.out.println("Codigo de validacion: " + tituloRegistral.obtenerCodigoValidacion());
        System.out.println("Firma digital: " + tituloRegistral.obtenerFirmaDigital());
        System.out.println("Jurisdiccion: " + tituloCertificado.obtenerJurisdiccion());

        try {
            Contexto_Titulo_Propiedad_Ejercicio_20 contextoInvalido = new Contexto_Titulo_Propiedad_Ejercicio_20(
                    "Omar",
                    "123",
                    "Calle 1",
                    "codigo",
                    "matricula",
                    0L,
                    Jurisdiccion_Notarial_Ejercicio_20.NOTARIO_COMERCIAL_BOGOTA);
            creadorCertificado.crearTitulo(contextoInvalido);
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Validacion notarial rechazada: " + excepcion.getMessage());
        }
    }
}
