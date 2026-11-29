//Producto concreto: boton de escritorio.
public class Boton_Escritorio_Ejercicio_17 implements Componente_Interfaz_Ejercicio_17 {

    private final String texto;

    public Boton_Escritorio_Ejercicio_17(String texto) {
        this.texto = texto;
    }

    @Override
    public void renderizar() {
        System.out.println("[Escritorio] Boton rectangular: " + texto);
    }

    @Override
    public void interactuar(String evento) {
        System.out.println("[Escritorio] Click del mouse: " + evento);
    }

    @Override
    public String obtenerModo() {
        return "Escritorio";
    }

    @Override
    public String obtenerDimensiones() {
        return "160x40 px";
    }
}
