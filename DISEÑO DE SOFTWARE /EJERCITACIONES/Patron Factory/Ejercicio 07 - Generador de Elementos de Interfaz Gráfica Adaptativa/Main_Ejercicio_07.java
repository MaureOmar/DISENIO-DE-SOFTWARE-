public class Main_Ejercicio_07 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 07 | FACTORY METHOD | Generador de Elementos de Interfaz Gráfica Adaptativa ===");
        //Cada creador mantiene un unico estilo visual en toda la pantalla.
        Creador_Componentes_Visuales_Ejercicio_07 creadorOscuro = new Creador_Estilo_Oscuro_Ejercicio_07();
        Creador_Componentes_Visuales_Ejercicio_07 creadorMinimalista = new Creador_Estilo_Minimalista_Ejercicio_07();

        Componente_Visual_Ejercicio_07 botonOscuro = creadorOscuro.crearComponente(
                Tipo_Componente_Ejercicio_07.BOTON);
        Componente_Visual_Ejercicio_07 campoOscuro = creadorOscuro.crearComponente(
                Tipo_Componente_Ejercicio_07.CAMPO_TEXTO);
        Componente_Visual_Ejercicio_07 botonMinimalista = creadorMinimalista.crearComponente(
                Tipo_Componente_Ejercicio_07.BOTON);

        botonOscuro.renderizar();
        botonOscuro.interactuar("Aceptar");
        campoOscuro.renderizar();
        campoOscuro.interactuar("Omar");
        botonMinimalista.renderizar();
        botonMinimalista.interactuar("Continuar");

        System.out.println("Estilos del escritorio: " + botonOscuro.obtenerEstilo()
                + " y " + campoOscuro.obtenerEstilo());
        System.out.println("Estilo del movil: " + botonMinimalista.obtenerEstilo());
    }
}
