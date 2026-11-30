import java.util.ArrayList;
import java.util.List;

//Observador concreto: usuario que puede seguir varias categorias.
public class UsuarioNoticias_Ejercicio_07 implements Observador_Noticias_Ejercicio_07 {

    private final String nombre;
    private final List<Categoria_Noticia_Ejercicio_07> categoriasSeguidas = new ArrayList<>();

    public UsuarioNoticias_Ejercicio_07(String nombre) {
        this.nombre = nombre;
    }

    //Registra una categoria que sigue el usuario.
    public void seguirCategoria(Categoria_Noticia_Ejercicio_07 categoria) {
        categoriasSeguidas.add(categoria);
    }

    @Override
    public void recibirNoticia(Noticia_Ejercicio_07 noticia) {
        System.out.println("[NOTIFICACION " + nombre + "] " + noticia.getCategoria()
                + " | " + noticia.getTitulo() + " (" + noticia.getFecha() + ")");
    }

    public List<Categoria_Noticia_Ejercicio_07> getCategoriasSeguidas() {
        return categoriasSeguidas;
    }
}
