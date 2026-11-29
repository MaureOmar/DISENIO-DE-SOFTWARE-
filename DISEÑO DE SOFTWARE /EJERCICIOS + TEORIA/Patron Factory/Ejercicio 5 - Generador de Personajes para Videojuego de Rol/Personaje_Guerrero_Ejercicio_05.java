//Producto concreto para el guerrero.
public class Personaje_Guerrero_Ejercicio_05 implements Personaje_Ejercicio_05 {

    private final String nombre;
    private final int vida;
    private final int ataque;
    private final int defensa;
    private final String armaInicial;

    public Personaje_Guerrero_Ejercicio_05(String nombre, int vida, int ataque, int defensa, String armaInicial) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.armaInicial = armaInicial;
    }

    @Override
    public String obtenerNombre() {
        return nombre;
    }

    @Override
    public int obtenerVida() {
        return vida;
    }

    @Override
    public int obtenerAtaque() {
        return ataque;
    }

    @Override
    public int obtenerDefensa() {
        return defensa;
    }

    @Override
    public String obtenerArmaInicial() {
        return armaInicial;
    }

    @Override
    public void mostrarEstado() {
        System.out.println(nombre + " | vida: " + vida + " | ataque: " + ataque
                + " | defensa: " + defensa + " | arma: " + armaInicial);
    }
}
