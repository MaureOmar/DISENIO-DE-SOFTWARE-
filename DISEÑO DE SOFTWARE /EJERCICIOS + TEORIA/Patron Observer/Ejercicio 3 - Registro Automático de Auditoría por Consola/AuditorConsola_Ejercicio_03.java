//Observador concreto: auditor que escribe en la consola.
public class AuditorConsola_Ejercicio_03 implements Observador_Auditoria_Ejercicio_03 {

    @Override
    public void registrarOperacion(String operacion, Empleado_Ejercicio_03 empleado, String detalle) {
        System.out.println("[AUDITORIA CONSOLA] " + operacion + " | Id: " + empleado.getId()
                + " | " + empleado.getNombre() + " | " + detalle);
    }
}
