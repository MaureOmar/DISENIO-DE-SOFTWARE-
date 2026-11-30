public class Main_Observer_Ejercicio_02 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 02 | OBSERVER | Sincronizador de Interfaz para Reproductor Multimedia ===");
        ReproductorMultimedia_Ejercicio_02 reproductor = new ReproductorMultimedia_Ejercicio_02();

        //Los componentes visuales se suscriben sin conocer la implementacion interna del motor.
        BarraReproduccion_Ejercicio_02 barra = new BarraReproduccion_Ejercicio_02();
        MiniaturaFlotante_Ejercicio_02 miniatura = new MiniaturaFlotante_Ejercicio_02();
        WidgetEscritorio_Ejercicio_02 widget = new WidgetEscritorio_Ejercicio_02();

        reproductor.registrarObservador(barra);
        reproductor.registrarObservador(miniatura);
        reproductor.registrarObservador(widget);

        reproductor.cargarCancion("Bella Ciao");
        reproductor.iniciarReproduccion();
        reproductor.pausarReproduccion();
        reproductor.finalizarReproduccion();

        //Al quitar un componente, deja de recibir avisos.
        reproductor.removerObservador(miniatura);
        reproductor.cargarCancion("ElРисo");

        System.out.println("Cancion actual: " + reproductor.getCancionActual());
    }
}
