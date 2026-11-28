public class GestorConexion {

    //atributo instancia estatico
    private static GestorConexion instancia;

    //estado de conexion
    private boolean ConexionActiva = false;



    //COnstructor Privado
    private GestorConexion (){

    }

    //metodo de getinstancia
    public static GestorConexion getInstancia(){

        if(instancia == null){
            instancia = new GestorConexion();
        }
        return instancia;
    }

    //metodo donde conectamos

    public void conectar (){
        if (! ConexionActiva){
            ConexionActiva = true;
            System.out.println("Conexion a la bases de datos establecida con éxito");
        }else {
            System.out.println("la conexion está activa ya de por si ");
        }
    }

    //simulacion de consulta a la base de datos
    public void ejecutarConsulta (String consulta){
        if(ConexionActiva){
            System.out.println("Ejecuntado Consulta: "+ consulta);
        }else{
            System.out.println("Error: Primero debes coenctarte a la Base de datos ");
        }
    }


    //simular actualizacion
    public void EjecutarActualizacion (String actualizacion){
        if(ConexionActiva){
            System.out.println("Ejecutando actualizacion ");
        }else{
            System.out.println("Error al consultar actualizacion , debes conectarte a la Base de datos primero");
        }
    }
}


