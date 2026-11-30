public class Gestor_Temas {

    //creo la instancia
    private static Gestor_Temas Instancia;

    //creo atributo de los temas
    private String temaActual;

    //creo constructor privado
    private Gestor_Temas(){
        //iniciamos con el modo claro
        this.temaActual = "Claro";
    }

    //habilitamos el metodo de la isntancai
    public static Gestor_Temas getInstancia(){
        if(Instancia==null){
            Instancia = new Gestor_Temas();
        }

        return Instancia;
    }


    //creo metodo de cambiar tema
    public void CambiarTema(String NuevoTema){
        NuevoTema.equals("Claro");{
            System.out.println("- Cambiado de tema");
            temaActual = NuevoTema;
            System.out.println("- Tema cambiado con éxito");
        }

    }

        //metodo de obtener o conmsultar el tema
        public String ConsultarelTema(){
            System.out.println("-Consulta del tema actual tomada//");
            return "Tu tema actual es: " + temaActual ;
        }




}
