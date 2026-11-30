//Creador concreto que construye perfiles de estudiante.
public class Creador_Perfil_Estudiante_Ejercicio_11 extends Creador_Perfil_Usuario_Ejercicio_11 {

    @Override
    public Perfil_Usuario_Ejercicio_11 crearPerfil(String nombre) {
        return new Perfil_Estudiante_Ejercicio_11(nombre);
    }
}
