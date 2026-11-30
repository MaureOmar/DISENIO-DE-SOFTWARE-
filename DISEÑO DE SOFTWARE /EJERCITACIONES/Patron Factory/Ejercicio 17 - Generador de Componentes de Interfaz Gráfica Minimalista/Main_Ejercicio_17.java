public class Main_Ejercicio_17 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 17 | FACTORY METHOD | Generador de Componentes de Interfaz Gráfica Minimalista ===");
        //Cada creador mantiene dimensiones y comportamiento coherentes para un modo.
        Creador_Componentes_Interfaz_Ejercicio_17 creadorEscritorio =
                new Creador_Modo_Escritorio_Ejercicio_17();
        Creador_Componentes_Interfaz_Ejercicio_17 creadorMovil = new Creador_Modo_Movil_Ejercicio_17();

        Componente_Interfaz_Ejercicio_17 botonEscritorio = creadorEscritorio.crearComponente(
                Tipo_Componente_Interfaz_Ejercicio_17.BOTON);
        Componente_Interfaz_Ejercicio_17 etiquetaEscritorio = creadorEscritorio.crearComponente(
                Tipo_Componente_Interfaz_Ejercicio_17.ETIQUETA);
        Componente_Interfaz_Ejercicio_17 botonMovil = creadorMovil.crearComponente(
                Tipo_Componente_Interfaz_Ejercicio_17.BOTON);

        botonEscritorio.renderizar();
        botonEscritorio.interactuar("Abrir menu");
        etiquetaEscritorio.renderizar();
        botonMovil.renderizar();
        botonMovil.interactuar("Desplazar pantalla");

        System.out.println("Modo escritorio: " + botonEscritorio.obtenerModo()
                + " | dimensiones: " + botonEscritorio.obtenerDimensiones());
        System.out.println("Modo movil: " + botonMovil.obtenerModo()
                + " | dimensiones: " + botonMovil.obtenerDimensiones());
    }
}
