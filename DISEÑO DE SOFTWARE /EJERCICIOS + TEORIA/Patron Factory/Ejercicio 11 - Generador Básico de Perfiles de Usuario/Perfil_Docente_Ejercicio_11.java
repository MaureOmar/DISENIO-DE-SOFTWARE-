import java.util.List;

//Producto concreto para docentes.
public class Perfil_Docente_Ejercicio_11 implements Perfil_Usuario_Ejercicio_11 {

    private final String nombre;
    private final List<String> permisos;

    public Perfil_Docente_Ejercicio_11(String nombre) {
        this.nombre = nombre;
        this.permisos = List.of("consultar_catalogo", "gestionar_material", "proponer_actividades");
    }

    @Override
    public String obtenerNombre() {
        return nombre;
    }

    @Override
    public String obtenerRol() {
        return "Docente";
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
