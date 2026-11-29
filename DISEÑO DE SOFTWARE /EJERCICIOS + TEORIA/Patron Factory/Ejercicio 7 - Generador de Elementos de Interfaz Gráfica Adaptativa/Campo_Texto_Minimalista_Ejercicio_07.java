//Producto concreto: campo de texto con estilo minimalista movil.
public class Campo_Texto_Minimalista_Ejercicio_07 implements Componente_Visual_Ejercicio_07 {

    private final String etiqueta;

    public Campo_Texto_Minimalista_Ejercicio_07(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public void renderizar() {
        System.out.println("[Minimalista movil] Campo de texto: " + etiqueta);
    }

    @Override
    public void interactuar(String accion) {
        System.out.println("[Minimalista movil] Texto escrito: " + accion);
    }

    @Override
    public String obtenerEstilo() {
        return "Minimalista movil";
    }
}
