//Producto concreto: boton con estilo oscuro.
public class Boton_Oscuro_Ejercicio_07 implements Componente_Visual_Ejercicio_07 {

    private final String texto;

    public Boton_Oscuro_Ejercicio_07(String texto) {
        this.texto = texto;
    }

    @Override
    public void renderizar() {
        System.out.println("[Oscuro] Boton: " + texto);
    }

    @Override
    public void interactuar(String accion) {
        System.out.println("[Oscuro] Boton pulsado: " + accion);
    }

    @Override
    public String obtenerEstilo() {
        return "Oscuro";
    }
}
