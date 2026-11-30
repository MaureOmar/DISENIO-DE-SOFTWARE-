public class Main_Ejercicio_15 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 15 | FACTORY METHOD | Generador de Enemigos para Videojuego de Acción ===");
        //El cliente elige el tipo de enemigo mediante el creador correspondiente.
        Creador_Enemigo_Ejercicio_15 creadorSoldado = new Creador_Soldado_Raso_Ejercicio_15();
        Creador_Enemigo_Ejercicio_15 creadorDron = new Creador_Dron_Combate_Ejercicio_15();

        Enemigo_Ejercicio_15 soldado = creadorSoldado.crearEnemigo("Soldado raso");
        Enemigo_Ejercicio_15 dron = creadorDron.crearEnemigo("Dron de combate");

        System.out.println(soldado.obtenerNombre() + " | salud: " + soldado.obtenerSalud()
                + " | dano: " + soldado.obtenerDanioAtaque() + " | velocidad: " + soldado.obtenerVelocidad());
        System.out.println("Comportamiento: " + soldado.obtenerComportamientoTactico());
        soldado.actuar();

        System.out.println(dron.obtenerNombre() + " | salud: " + dron.obtenerSalud()
                + " | dano: " + dron.obtenerDanioAtaque() + " | velocidad: " + dron.obtenerVelocidad());
        System.out.println("Comportamiento: " + dron.obtenerComportamientoTactico());
        dron.actuar();
    }
}
