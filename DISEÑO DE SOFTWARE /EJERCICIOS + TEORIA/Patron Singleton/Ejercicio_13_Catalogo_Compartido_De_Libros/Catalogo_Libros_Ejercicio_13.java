import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Catalogo_Libros_Ejercicio_13 {

    private static final Catalogo_Libros_Ejercicio_13 Instancia = new Catalogo_Libros_Ejercicio_13();

    //La coleccion permanece encapsulada dentro del Singleton.
    private final Map<String, Libro_Ejercicio_13> libros = new HashMap<>();

    private Catalogo_Libros_Ejercicio_13() {
    }

    public static Catalogo_Libros_Ejercicio_13 getInstancia() {
        return Instancia;
    }

    public boolean incorporarLibro(String codigo, String titulo, String autor, int cantidadEjemplares) {
        if (codigo == null || codigo.isBlank() || titulo == null || titulo.isBlank()
                || cantidadEjemplares < 0 || libros.containsKey(codigo)) {
            return false;
        }

        libros.put(codigo, new Libro_Ejercicio_13(codigo, titulo, autor, cantidadEjemplares));
        return true;
    }

    public List<Libro_Ejercicio_13> buscarPorTitulo(String titulo) {
        List<Libro_Ejercicio_13> resultado = new ArrayList<>();
        String textoBusqueda = titulo.toLowerCase(Locale.ROOT);

        for (Libro_Ejercicio_13 libro : libros.values()) {
            if (libro.getTitulo().toLowerCase(Locale.ROOT).contains(textoBusqueda)) {
                resultado.add(libro);
            }
        }

        return List.copyOf(resultado);
    }

    public List<Libro_Ejercicio_13> buscarPorAutor(String autor) {
        List<Libro_Ejercicio_13> resultado = new ArrayList<>();
        String textoBusqueda = autor.toLowerCase(Locale.ROOT);

        for (Libro_Ejercicio_13 libro : libros.values()) {
            if (libro.getAutor().toLowerCase(Locale.ROOT).contains(textoBusqueda)) {
                resultado.add(libro);
            }
        }

        return List.copyOf(resultado);
    }

    public boolean actualizarCantidadEjemplares(String codigo, int cantidadEjemplares) {
        Libro_Ejercicio_13 libro = libros.get(codigo);
        if (libro == null || cantidadEjemplares < 0) {
            return false;
        }

        //Reemplazamos el objeto inmutable para mantener el control desde el catalogo.
        libros.put(codigo, new Libro_Ejercicio_13(
                libro.getCodigo(), libro.getTitulo(), libro.getAutor(), cantidadEjemplares));
        return true;
    }

    public Libro_Ejercicio_13 obtenerLibro(String codigo) {
        return libros.get(codigo);
    }

    public int obtenerCantidadLibros() {
        return libros.size();
    }
}
