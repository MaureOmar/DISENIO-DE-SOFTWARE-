public class Administrador_De_Hardware {


     //implemento isntancia
    private static Administrador_De_Hardware Instancia;

    //Atributo de activación
    private boolean Disponible = true;


        //Constructor privado
    private Administrador_De_Hardware(){

    }


    //metodo de get instanse
    public static Administrador_De_Hardware getInstancia(){

        //validamos si la instancia no existe
        if (Instancia == null){
            //creamos una
            Instancia = new Administrador_De_Hardware();
        }
        //si existe retornamos a ella
        return Instancia;
    }


        //metodo de enviarComando
    public void enviarComando(String comando) {
        //chequeamos que el comando esté disponible
        if(Disponible == true){
            System.out.println("Dispositivo encontrado , enviando Comandos...");
        }else{
            System.out.println("Dispositivo no encontrado , no se pueden enviar comandos.");
        }
    }

    //funcion que lee el estado del dispositivo
    public String LeerEstado (){
        //chequeamos si el dispositivo esta siendo operado
        if(Disponible==true){
            //si si , mostramos que se encuentra operando
            return ("Dispositivo se encuentra Operativo actualmente");
        }else{
            // si no , mostramos que no se encuentra en servicio
            return ("Dispositivo no se encuentra en Servicio");
        }

    }






























}

