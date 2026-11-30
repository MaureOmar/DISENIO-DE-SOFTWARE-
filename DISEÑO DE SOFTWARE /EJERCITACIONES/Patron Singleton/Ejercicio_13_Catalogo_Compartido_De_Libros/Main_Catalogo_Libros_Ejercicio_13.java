public class Main_Catalogo_Libros_Ejercicio_13 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 13 | SINGLETON | 13 Catalogo Compartido De Libros ===");
        Pantalla_Personal_Ejercicio_13 pantallaPersonal = new Pantalla_Personal_Ejercicio_13();
        Pantalla_Consulta_Ejercicio_13 pantallaConsulta = new Pantalla_Consulta_Ejercicio_13();

        System.out.println("Ambas pantallas utilizan el mismo catalogo: "
                + (pantallaPersonal.obtenerCatalogo() == pantallaConsulta.obtenerCatalogo()));

        pantallaPersonal.incorporarLibro("LIB-001", "Cien anos de soledad", "Gabriel Garcia Marquez", 4);
        pantallaPersonal.incorporarLibro("LIB-002", "El Hobbit", "J.R.R. Tolkien", 3);

        //La pantalla de consulta observa el agregado sin volver a cargar los datos.
        Libro_Ejercicio_13 libroConsultado = pantallaConsulta.obtenerLibro("LIB-001");
        System.out.println("Libro visible desde consulta: " + libroConsultado.getTitulo()
                + " | ejemplares: " + libroConsultado.getCantidadEjemplares());

        System.out.println("Busqueda por titulo: "
                + pantallaConsulta.buscarPorTitulo("Cien anos").size() + " resultado");
        System.out.println("Busqueda por autor: "
                + pantallaConsulta.buscarPorAutor("Tolkien").size() + " resultado");

        pantallaPersonal.actualizarCantidadEjemplares("LIB-001", 6);
        System.out.println("Ejemplares actualizados y visibles: "
                + pantallaConsulta.obtenerLibro("LIB-001").getCantidadEjemplares());

        System.out.println("Codigo duplicado rechazado: "
                + !pantallaPersonal.incorporarLibro("LIB-001", "Otro", "Otro", 1));
        System.out.println("Titulo vacio rechazado: "
                + !pantallaPersonal.incorporarLibro("LIB-003", " ", "Autor", 1));
        System.out.println("Cantidad negativa rechazada: "
                + !pantallaPersonal.incorporarLibro("LIB-004", "Libro", "Autor", -1));
    }
}
