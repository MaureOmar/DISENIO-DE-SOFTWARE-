public class Main_Ejercicio_05 {

    public static void main(String[] args) {
        //El cliente elige la clase deseada mediante el creador correspondiente.
        Creador_Personaje_Ejercicio_05 creadorGuerrero = new Creador_Personaje_Guerrero_Ejercicio_05();
        Creador_Personaje_Ejercicio_05 creadorMago = new Creador_Personaje_Mago_Ejercicio_05();
        Creador_Personaje_Ejercicio_05 creadorArquero = new Creador_Personaje_Arquero_Ejercicio_05();

        //Los personajes y sus atributos iniciales se crean mediante el Factory Method.
        Personaje_Ejercicio_05 guerrero = creadorGuerrero.crearPersonaje("Aldor");
        Personaje_Ejercicio_05 mago = creadorMago.crearPersonaje("Elira");
        Personaje_Ejercicio_05 arquero = creadorArquero.crearPersonaje("Riven");

        guerrero.mostrarEstado();
        mago.mostrarEstado();
        arquero.mostrarEstado();
    }
}
