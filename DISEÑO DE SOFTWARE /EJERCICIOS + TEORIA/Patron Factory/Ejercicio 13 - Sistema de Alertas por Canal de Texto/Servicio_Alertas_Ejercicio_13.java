//Consumidor que trabaja solamente con la interfaz de alertas.
public class Servicio_Alertas_Ejercicio_13 {

    private final Creador_Alerta_Ejercicio_13 creador;

    public Servicio_Alertas_Ejercicio_13(Creador_Alerta_Ejercicio_13 creador) {
        this.creador = creador;
    }

    public void enviarAlerta(String mensaje) {
        Alerta_Ejercicio_13 alerta = creador.crearAlerta();
        System.out.println("Canal utilizado: " + alerta.obtenerCanal());
        alerta.enviarAlerta(mensaje);
    }
}
