//Producto concreto: boton compacto para dispositivo movil.
public class Boton_Movil_Ejercicio_17 implements Componente_Interfaz_Ejercicio_17 {

    private final String texto;

    public Boton_Movil_Ejercicio_17(String texto) {
        this.texto = texto;
    }

    @Override
    public void renderizar() {
        System.out.println("[Movil] Boton compacto: " + texto);
    }

    @Override
    public void interactuar(String evento) {
        System.out.println("[Movil] Toque de pantalla: " + evento);
    }

    @Override
    public String obtenerModo() {
        return "Movil";
    }

    @Override
    public String obtenerDimensiones() {
        return "96x40 px";
    }
}
