//Producto concreto: campo de texto con estilo oscuro.
public class Campo_Texto_Oscuro_Ejercicio_07 implements Componente_Visual_Ejercicio_07 {

    private final String etiqueta;

    public Campo_Texto_Oscuro_Ejercicio_07(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public void renderizar() {
        System.out.println("[Oscuro] Campo de texto: " + etiqueta);
    }

    @Override
    public void interactuar(String accion) {
        System.out.println("[Oscuro] Texto escrito: " + accion);
    }

    @Override
    public String obtenerEstilo() {
        return "Oscuro";
    }
}
