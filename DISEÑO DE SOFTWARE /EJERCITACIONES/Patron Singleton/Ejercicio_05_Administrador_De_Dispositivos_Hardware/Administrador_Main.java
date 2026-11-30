public class Administrador_Main {

    public static void main (String args []){
    System.out.println("=== EJERCICIO 05 | SINGLETON | 05 Administrador De Dispositivos Hardware ===");

        //solicito objeto mediante getInstancia()
       Administrador_De_Hardware Operador = Administrador_De_Hardware.getInstancia();

       //llamamos los métodos de la clase Administrador_Hardware
        //simulamos el envio de un comando que le pide iniciar el motor
        Operador.enviarComando("Engine_Strart");

        //ahora el programa lee su estado
        System.out.println(Operador.LeerEstado());


        //compruebo singleton
        //solicito una segunda instancia antes de arrancar
        Administrador_De_Hardware Operador2 = Administrador_De_Hardware.getInstancia();

            if (Operador == Operador2){
                System.out.println("True");
            }else{
                System.out.println("Error , scanned False");
            }
    }








}
