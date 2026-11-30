public class Main_Ejercicio_11 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 11 | FACTORY METHOD | Generador Básico de Perfiles de Usuario ===");
        //El cliente solicita perfiles mediante las factorias concretas.
        Creador_Perfil_Usuario_Ejercicio_11 creadorEstudiante = new Creador_Perfil_Estudiante_Ejercicio_11();
        Creador_Perfil_Usuario_Ejercicio_11 creadorDocente = new Creador_Perfil_Docente_Ejercicio_11();

        Perfil_Usuario_Ejercicio_11 estudiante = creadorEstudiante.crearPerfil("Omar");
        Perfil_Usuario_Ejercicio_11 docente = creadorDocente.crearPerfil("Lic. Sandra");

        estudiante.mostrarPerfil();
        docente.mostrarPerfil();

        System.out.println("El estudiante puede reservar libros: "
                + estudiante.tienePermiso("reservar_libros"));
        System.out.println("El docente puede gestionar material: "
                + docente.tienePermiso("gestionar_material"));
    }
}
