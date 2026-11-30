//Clase auxiliar con la informacion de una noticia publicada.
public class Noticia_Ejercicio_07 {

    private final String titulo;
    private final String contenido;
    private final Categoria_Noticia_Ejercicio_07 categoria;
    private final String fecha;

    public Noticia_Ejercicio_07(String titulo, String contenido,
                                Categoria_Noticia_Ejercicio_07 categoria, String fecha) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.categoria = categoria;
        this.fecha = fecha;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public Categoria_Noticia_Ejercicio_07 getCategoria() {
        return categoria;
    }

    public String getFecha() {
        return fecha;
    }
}
