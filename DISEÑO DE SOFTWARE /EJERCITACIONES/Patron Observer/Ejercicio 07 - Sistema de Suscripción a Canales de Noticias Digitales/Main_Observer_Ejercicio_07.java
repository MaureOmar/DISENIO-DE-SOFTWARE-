public class Main_Observer_Ejercicio_07 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 07 | OBSERVER | Sistema de Suscripción a Canales de Noticias Digitales ===");
        GestorNoticias_Ejercicio_07 gestor = new GestorNoticias_Ejercicio_07();

        UsuarioNoticias_Ejercicio_07 usuarioTecnologia = new UsuarioNoticias_Ejercicio_07("Omar");
        UsuarioNoticias_Ejercicio_07 usuarioDeportes = new UsuarioNoticias_Ejercicio_07("Sandra");
        UsuarioNoticias_Ejercicio_07 usuarioGeneral = new UsuarioNoticias_Ejercicio_07("Carlos");

        //Cada usuario se suscribe a las categorias que le interesan.
        gestor.suscribir(Categoria_Noticia_Ejercicio_07.TECNOLOGIA, usuarioTecnologia);
        gestor.suscribir(Categoria_Noticia_Ejercicio_07.TECNOLOGIA, usuarioGeneral);
        gestor.suscribir(Categoria_Noticia_Ejercicio_07.DEPORTES, usuarioDeportes);
        gestor.suscribir(Categoria_Noticia_Ejercicio_07.ECONOMIA, usuarioGeneral);

        usuarioTecnologia.seguirCategoria(Categoria_Noticia_Ejercicio_07.TECNOLOGIA);
        usuarioDeportes.seguirCategoria(Categoria_Noticia_Ejercicio_07.DEPORTES);
        usuarioGeneral.seguirCategoria(Categoria_Noticia_Ejercicio_07.TECNOLOGIA);
        usuarioGeneral.seguirCategoria(Categoria_Noticia_Ejercicio_07.ECONOMIA);

        //Solo reciben la noticia los suscritos a la categoria publicada.
        gestor.publicar(new Noticia_Ejercicio_07("Nueva GPU", "Presentan una GPU mas eficiente",
                Categoria_Noticia_Ejercicio_07.TECNOLOGIA, "29/11/2026"));
        gestor.publicar(new Noticia_Ejercicio_07("Final del campeonato", "Gano el equipo local",
                Categoria_Noticia_Ejercicio_07.DEPORTES, "29/11/2026"));
        gestor.publicar(new Noticia_Ejercicio_07("Inflacion mensual", "La inflacion fue del 2,1%",
                Categoria_Noticia_Ejercicio_07.ECONOMIA, "29/11/2026"));

        //Una cancelacion dinamica deja de recibir avisos de esa categoria.
        gestor.cancelarSuscripcion(Categoria_Noticia_Ejercicio_07.TECNOLOGIA, usuarioGeneral);
        gestor.publicar(new Noticia_Ejercicio_07("Actualizacion del lenguaje", "Llega la version 25",
                Categoria_Noticia_Ejercicio_07.TECNOLOGIA, "30/11/2026"));

        System.out.println("Suscriptores de Tecnologia: "
                + gestor.getCantidadSuscriptores(Categoria_Noticia_Ejercicio_07.TECNOLOGIA));
    }
}
