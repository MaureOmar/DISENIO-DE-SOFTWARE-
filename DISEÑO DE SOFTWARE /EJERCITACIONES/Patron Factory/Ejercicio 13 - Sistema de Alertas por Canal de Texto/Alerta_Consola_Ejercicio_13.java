//Producto concreto que imprime las alertas en la consola.
public class Alerta_Consola_Ejercicio_13 implements Alerta_Ejercicio_13 {

    @Override
    public void enviarAlerta(String mensaje) {
        System.out.println("[ALERTA DE CONSOLA] " + mensaje);
    }

    @Override
    public String obtenerCanal() {
        return "Consola del sistema";
    }
}
