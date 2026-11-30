public class Pantalla_Personal_Ejercicio_13 {

    private final Catalogo_Libros_Ejercicio_13 catalogo;

    public Pantalla_Personal_Ejercicio_13() {
        catalogo = Catalogo_Libros_Ejercicio_13.getInstancia();
    }

    public boolean incorporarLibro(String codigo, String titulo, String autor, int cantidadEjemplares) {
        return catalogo.incorporarLibro(codigo, titulo, autor, cantidadEjemplares);
    }

    public boolean actualizarCantidadEjemplares(String codigo, int cantidadEjemplares) {
        return catalogo.actualizarCantidadEjemplares(codigo, cantidadEjemplares);
    }

    public Catalogo_Libros_Ejercicio_13 obtenerCatalogo() {
        return catalogo;
    }
}
