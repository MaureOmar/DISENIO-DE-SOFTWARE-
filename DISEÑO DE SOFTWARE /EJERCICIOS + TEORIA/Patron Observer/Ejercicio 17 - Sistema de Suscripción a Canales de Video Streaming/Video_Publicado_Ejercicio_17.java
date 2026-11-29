//Clase auxiliar con los datos de un video publicado.
public class Video_Publicado_Ejercicio_17 {

    private final String titulo;
    private final String canal;
    private final String fecha;

    public Video_Publicado_Ejercicio_17(String titulo, String canal, String fecha) {
        this.titulo = titulo;
        this.canal = canal;
        this.fecha = fecha;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCanal() {
        return canal;
    }

    public String getFecha() {
        return fecha;
    }
}
