import java.util.List;

//Producto concreto para estudiantes.
public class Perfil_Estudiante_Ejercicio_11 implements Perfil_Usuario_Ejercicio_11 {

    private final String nombre;
    private final List<String> permisos;

    public Perfil_Estudiante_Ejercicio_11(String nombre) {
        this.nombre = nombre;
        this.permisos = List.of("consultar_catalogo", "reservar_libros", "consultar_prestamos");
    }

    @Override
    public String obtenerNombre() {
        return nombre;
    }

    @Override
    public String obtenerRol() {
        return "Estudiante";
    }

    @Override
    public List<String> obtenerPermisos() {
        return permisos;
    }

    @Override
    public boolean tienePermiso(String permiso) {
        return permisos.contains(permiso);
    }

    @Override
    public void mostrarPerfil() {
        System.out.println(nombre + " | rol: " + obtenerRol() + " | permisos: " + permisos);
    }
}
