public class Main_Ejercicio_01 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 01 | FACTORY METHOD | Generador Básico de Documentos de Texto ===");
        //El cliente elige un creador, pero no crea directamente el producto.
        Creador_Documento_Ejercicio_01 creadorTexto = new Creador_Documento_Texto_Plano_Ejercicio_01();
        Creador_Documento_Ejercicio_01 creadorEnriquecido = new Creador_Documento_Enriquecido_Ejercicio_01();

        //Cada creador devuelve su producto concreto a traves del metodo de fabrica.
        Documento_Ejercicio_01 documentoTexto = creadorTexto.crearDocumento();
        Documento_Ejercicio_01 documentoEnriquecido = creadorEnriquecido.crearDocumento();

        System.out.println("Tipo del primer documento: " + documentoTexto.obtenerTipo());
        documentoTexto.abrir();

        System.out.println("Tipo del segundo documento: " + documentoEnriquecido.obtenerTipo());
        documentoEnriquecido.abrir();
    }
}
