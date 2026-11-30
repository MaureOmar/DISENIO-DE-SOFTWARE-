public class Gestor_Temas_Main {


    public static void main (String[] args){
    System.out.println("=== EJERCICIO 06 | SINGLETON | 06 Gestor De Temas ===");
        // pido el objeto
        Gestor_Temas Temas = Gestor_Temas.getInstancia();

        //consultamos el tema inicial del programa
        System.out.println(Temas.ConsultarelTema());

        // cambiamos el tema
        Temas.CambiarTema("Oscuro");


        //volvemos a consultar el nuevo cambio
        System.out.println(Temas.ConsultarelTema());

        // verificamos singleton (conectamos ambas variables con la misma instancia

        //creo una segunda variable de tipo Gestor_tema
        Gestor_Temas Temas0 = Gestor_Temas.getInstancia();

        if(Temas == Temas){
            System.out.println("True , se cumple el patron Singleton");
        }else{
            System.out.println("False , no se cumple el patron Singleton");
        }

    }










}
