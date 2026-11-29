//Observador concreto: sistema de iluminacion interior con regulador.
public class Sistema_Iluminacion_Ejercicio_15 implements Observador_Luz_Ejercicio_15 {

    private int nivelLuces;

    @Override
    public void intensidadLuzCambiada(double intensidadLuz) {
        //Las luces se atenuan cuando hay mucha luz natural.
        if (intensidadLuz > 70.0) {
            nivelLuces = 20;
        } else if (intensidadLuz > 30.0) {
            nivelLuces = 60;
        } else {
            nivelLuces = 100;
        }

        System.out.println("[ILUMINACION] Nivel de luces interiores: " + nivelLuces + "%");
    }

    public int getNivelLuces() {
        return nivelLuces;
    }
}
