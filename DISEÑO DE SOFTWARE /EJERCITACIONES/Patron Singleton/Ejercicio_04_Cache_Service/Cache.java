import java.util.HashMap;

public class Cache {

    //creamos una instancia
    private static Cache Instancia;

    // creamos y confuiguramos el Hash
    private HashMap<String, String> usuarios;

    //metodo privado
    private Cache() {
        usuarios = new HashMap<>();
    }


    //metodo getinstance
    public static Cache getInstancia() {

        if (Instancia == null) {
            Instancia = new Cache();
        }

        return Instancia;
    }




    //funcion para guardar info de usuarios
    public void guardar(String clave, String perfil) {

        //validamos si existe la clave de ese usuario
        if (usuarios.containsKey(clave)) {

            usuarios.put(clave, perfil);
            System.out.println("Usuario actualziado");

        } else {
            //si no existe re-registramos
            usuarios.put(clave, perfil);
            System.out.println("Usuario registrado correctamente");
        }

    }


    //funcion de obtencion
    public String obtener(String clave) {
        if (usuarios.containsKey(clave)) {
            return usuarios.get(clave);
        } else {
            return "el usuario no existe";
        }
    }


    //funcion eliminar
    public void eliminar(String clave) {
        if (usuarios.containsKey(clave)) {
            usuarios.remove(clave);
            System.out.println("Usuario eliminado correctamente.");
        } else {
            System.out.println("El usuario no existe.");
        }
    }

}