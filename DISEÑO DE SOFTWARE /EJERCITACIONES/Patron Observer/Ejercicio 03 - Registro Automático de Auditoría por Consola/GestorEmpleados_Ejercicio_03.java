import java.util.ArrayList;
import java.util.List;

//Sujeto Observable: el gestor de empleados avisa de cada operacion sobre sus registros.
public class GestorEmpleados_Ejercicio_03 {

    private final List<Observador_Auditoria_Ejercicio_03> observadores = new ArrayList<>();
    private final List<Empleado_Ejercicio_03> empleados = new ArrayList<>();

    //Suscribe un auditor de forma dinamica.
    public void suscribirAuditor(Observador_Auditoria_Ejercicio_03 auditor) {
        if (auditor != null && !observadores.contains(auditor)) {
            observadores.add(auditor);
            System.out.println("Auditor registrado: " + auditor.getClass().getSimpleName());
        }
    }

    //Elimina un auditor de la lista.
    public void desuscribirAuditor(Observador_Auditoria_Ejercicio_03 auditor) {
        if (observadores.remove(auditor)) {
            System.out.println("Auditor eliminado: " + auditor.getClass().getSimpleName());
        }
    }

    //Da de alta un empleado y notifica la operacion.
    public void registrarEmpleado(Empleado_Ejercicio_03 empleado) {
        empleados.add(empleado);
        notificar("ALTA", empleado, "Empleado agregado alPadron");
    }

    //Elimina un empleado y notifica la operacion.
    public void eliminarEmpleado(Empleado_Ejercicio_03 empleado) {
        if (empleados.remove(empleado)) {
            notificar("BAJA", empleado, "Empleado eliminado del padron");
        }
    }

    //Modifica los datos de un empleado y notifica la operacion.
    public void actualizarEmpleado(Empleado_Ejercicio_03 empleado, String puesto, double salario) {
        empleado.setPuesto(puesto);
        empleado.setSalario(salario);
        notificar("MODIFICACION", empleado, "Puesto: " + puesto + " | Salario: " + salario);
    }

    //Envia la operacion a todos los auditores suscritos.
    private void notificar(String operacion, Empleado_Ejercicio_03 empleado, String detalle) {
        for (Observador_Auditoria_Ejercicio_03 observador : observadores) {
            observador.registrarOperacion(operacion, empleado, detalle);
        }
    }

    public List<Empleado_Ejercicio_03> getEmpleados() {
        return empleados;
    }

    public int getCantidadObservadores() {
        return observadores.size();
    }
}
