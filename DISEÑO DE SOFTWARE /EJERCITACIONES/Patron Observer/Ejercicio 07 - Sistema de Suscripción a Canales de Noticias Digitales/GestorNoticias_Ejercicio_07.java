import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

//Sujeto Observable: el gestor de noticias administra los suscriptores por categoria.
public class GestorNoticias_Ejercicio_07 {

    //Cada categoria tiene su propia lista de observadores suscritos.
    private final Map<Categoria_Noticia_Ejercicio_07, List<Observador_Noticias_Ejercicio_07>> suscriptores =
            new EnumMap<>(Categoria_Noticia_Ejercicio_07.class);

    public GestorNoticias_Ejercicio_07() {
        for (Categoria_Noticia_Ejercicio_07 categoria : Categoria_Noticia_Ejercicio_07.values()) {
            suscriptores.put(categoria, new ArrayList<>());
        }
    }

    //Suscribe un observador a una categoria.
    public void suscribir(Categoria_Noticia_Ejercicio_07 categoria, Observador_Noticias_Ejercicio_07 observador) {
        if (categoria == null || observador == null) {
            return;
        }

        List<Observador_Noticias_Ejercicio_07> lista = suscriptores.get(categoria);
        if (!lista.contains(observador)) {
            lista.add(observador);
            System.out.println("Suscriptor registrado en " + categoria);
        }
    }

    //Cancela la suscripcion de un observador a una categoria.
    public void cancelarSuscripcion(Categoria_Noticia_Ejercicio_07 categoria,
                                    Observador_Noticias_Ejercicio_07 observador) {
        List<Observador_Noticias_Ejercicio_07> lista = suscriptores.get(categoria);
        if (lista != null && lista.remove(observador)) {
            System.out.println("Suscripcion cancelada en " + categoria);
        }
    }

    //Publica una noticia y notifica solo a los suscritos de esa categoria.
    public void publicar(Noticia_Ejercicio_07 noticia) {
        System.out.println("Publicando noticia de " + noticia.getCategoria() + ": " + noticia.getTitulo());

        List<Observador_Noticias_Ejercicio_07> lista = suscriptores.get(noticia.getCategoria());
        for (Observador_Noticias_Ejercicio_07 observador : lista) {
            observador.recibirNoticia(noticia);
        }
    }

    public int getCantidadSuscriptores(Categoria_Noticia_Ejercicio_07 categoria) {
        return suscriptores.get(categoria).size();
    }
}
