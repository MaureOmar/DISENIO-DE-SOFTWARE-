//Producto concreto: etiqueta compacta para dispositivo movil.
public class Etiqueta_Movil_Ejercicio_17 implements Componente_Interfaz_Ejercicio_17 {

    private final String texto;

    public Etiqueta_Movil_Ejercicio_17(String texto) {
        this.texto = texto;
    }

    @Override
    public void renderizar() {
        System.out.println("[Movil] Etiqueta compacta: " + texto);
    }

    @Override
    public void interactuar(String evento) {
        System.out.println("[Movil] La etiqueta no recibe interacciones: " + evento);
    }

    @Override
    public String obtenerModo() {
        return "Movil";
    }

    @Override
    public String obtenerDimensiones() {
        return "140x20 px";
    }
}
