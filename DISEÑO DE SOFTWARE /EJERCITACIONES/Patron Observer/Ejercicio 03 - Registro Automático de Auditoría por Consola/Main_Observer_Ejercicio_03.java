public class Main_Observer_Ejercicio_03 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 03 | OBSERVER | Registro Automático de Auditoría por Consola ===");
        GestorEmpleados_Ejercicio_03 gestor = new GestorEmpleados_Ejercicio_03();

        //El gestor no conoce las clases concretas, solo la interfaz de auditoria.
        AuditorConsola_Ejercicio_03 auditorConsola = new AuditorConsola_Ejercicio_03();
        AuditorArchivo_Ejercicio_03 auditorArchivo = new AuditorArchivo_Ejercicio_03();

        gestor.suscribirAuditor(auditorConsola);
        gestor.suscribirAuditor(auditorArchivo);

        Empleado_Ejercicio_03 empleado = new Empleado_Ejercicio_03(101, "Omar Torres", "Programador", 850000.0);

        gestor.registrarEmpleado(empleado);
        gestor.actualizarEmpleado(empleado, "Analista Senior", 1100000.0);
        gestor.eliminarEmpleado(empleado);

        //Al desuscribir el auditor de archivo, deja de generar registros.
        gestor.desuscribirAuditor(auditorArchivo);

        gestor.registrarEmpleado(new Empleado_Ejercicio_03(102, "Sandra Gomez", "Diseñadora", 780000.0));

        System.out.println("Empleados en el padron: " + gestor.getEmpleados().size());
        System.out.println("Auditores activos: " + gestor.getCantidadObservadores());
    }
}
