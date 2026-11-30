public class BDD {



    public static void main (String [] args){
    System.out.println("=== EJERCICIO 02 | SINGLETON | 02 Gestor De Bases De Datos ===");


        //Obtener la única instancia
        GestorConexion gestor = GestorConexion.getInstancia();

        gestor.conectar();


        gestor.ejecutarConsulta(("Select * From Clientes"));


        gestor.EjecutarActualizacion("Update clientes Set nombre = Juan");

    }









}
