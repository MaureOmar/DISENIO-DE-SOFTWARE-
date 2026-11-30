import java.util.List;

//Producto comun para los perfiles de usuario.
public interface Perfil_Usuario_Ejercicio_11 {

    String obtenerNombre();

    String obtenerRol();

    List<String> obtenerPermisos();

    boolean tienePermiso(String permiso);

    void mostrarPerfil();
}
