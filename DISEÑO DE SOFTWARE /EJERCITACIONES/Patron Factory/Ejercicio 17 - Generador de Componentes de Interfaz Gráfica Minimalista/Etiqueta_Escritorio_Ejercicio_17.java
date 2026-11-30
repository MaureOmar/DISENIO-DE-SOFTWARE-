//Producto concreto: etiqueta de escritorio.
public class Etiqueta_Escritorio_Ejercicio_17 implements Componente_Interfaz_Ejercicio_17 {

    private final String texto;

    public Etiqueta_Escritorio_Ejercicio_17(String texto) {
        this.texto = texto;
    }

    @Override
    public void renderizar() {
        System.out.println("[Escritorio] Etiqueta de texto: " + texto);
    }

    @Override
    public void interactuar(String evento) {
        System.out.println("[Escritorio] La etiqueta no recibe interacciones: " + evento);
    }

    @Override
    public String obtenerModo() {
        return "Escritorio";
    }

    @Override
    public String obtenerDimensiones() {
        return "220x24 px";
    }
}
