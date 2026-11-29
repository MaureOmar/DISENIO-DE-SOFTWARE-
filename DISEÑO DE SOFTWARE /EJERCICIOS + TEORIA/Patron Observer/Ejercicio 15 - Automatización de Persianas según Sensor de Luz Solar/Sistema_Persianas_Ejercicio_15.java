//Observador concreto: sistema de persianas automaticas.
public class Sistema_Persianas_Ejercicio_15 implements Observador_Luz_Ejercicio_15 {

    private int porcentajeAbertura;

    @Override
    public void intensidadLuzCambiada(double intensidadLuz) {
        //Con mucha luz las persianas se cierran y con poca luz se abren.
        if (intensidadLuz > 70.0) {
            porcentajeAbertura = 0;
        } else if (intensidadLuz > 30.0) {
            porcentajeAbertura = 50;
        } else {
            porcentajeAbertura = 100;
        }

        System.out.println("[PERSIANAS] Apertura ajustada al " + porcentajeAbertura + "%");
    }

    public int getPorcentajeAbertura() {
        return porcentajeAbertura;
    }
}
