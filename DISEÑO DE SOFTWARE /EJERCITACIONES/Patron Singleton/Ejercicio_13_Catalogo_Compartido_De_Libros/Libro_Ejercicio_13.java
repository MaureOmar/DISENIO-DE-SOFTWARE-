public class Libro_Ejercicio_13 {

    private final String codigo;
    private final String titulo;
    private final String autor;
    private final int cantidadEjemplares;

    public Libro_Ejercicio_13(String codigo, String titulo, String autor, int cantidadEjemplares) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.cantidadEjemplares = cantidadEjemplares;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getCantidadEjemplares() {
        return cantidadEjemplares;
    }
}
