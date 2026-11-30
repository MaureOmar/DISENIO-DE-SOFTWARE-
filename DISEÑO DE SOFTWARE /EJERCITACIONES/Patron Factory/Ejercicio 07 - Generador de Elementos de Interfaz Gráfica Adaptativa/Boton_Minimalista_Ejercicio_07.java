//Producto concreto: boton con estilo minimalista movil.
public class Boton_Minimalista_Ejercicio_07 implements Componente_Visual_Ejercicio_07 {

    private final String texto;

    public Boton_Minimalista_Ejercicio_07(String texto) {
        this.texto = texto;
    }

    @Override
    public void renderizar() {
        System.out.println("[Minimalista movil] Boton: " + texto);
    }

    @Override
    public void interactuar(String accion) {
        System.out.println("[Minimalista movil] Boton pulsado: " + accion);
    }

    @Override
    public String obtenerEstilo() {
        return "Minimalista movil";
    }
}
