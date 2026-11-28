public class BDD {



    public static void main (String [] args){


        //Obtener la única instancia
        GestorConexion gestor = GestorConexion.getInstancia();

        gestor.conectar();


        gestor.ejecutarConsulta(("Select * From Clientes"));


        gestor.EjecutarActualizacion("Update clientes Set nombre = Juan");

    }









}
