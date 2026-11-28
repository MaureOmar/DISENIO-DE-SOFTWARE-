import java.util.List;

public class Pantalla_Consulta_Ejercicio_13 {

    private final Catalogo_Libros_Ejercicio_13 catalogo;

    public Pantalla_Consulta_Ejercicio_13() {
        catalogo = Catalogo_Libros_Ejercicio_13.getInstancia();
    }

    public List<Libro_Ejercicio_13> buscarPorTitulo(String titulo) {
        return catalogo.buscarPorTitulo(titulo);
    }

    public List<Libro_Ejercicio_13> buscarPorAutor(String autor) {
        return catalogo.buscarPorAutor(autor);
    }

    public Libro_Ejercicio_13 obtenerLibro(String codigo) {
        return catalogo.obtenerLibro(codigo);
    }

    public Catalogo_Libros_Ejercicio_13 obtenerCatalogo() {
        return catalogo;
    }
}
