//IMPORTO LIBRERIA DE FECHA TIEMPO DE JAVA
import java.time.LocalDate;
import java.time.LocalDateTime;


public class Registro_De_Eventos {


    //Instancia
    private static Registro_De_Eventos Instancia;


    //constructor privado
    private Registro_De_Eventos(){

    }

    //metodo get estático
    public static Registro_De_Eventos getInstancia(){

        if(Instancia == null){
            Instancia = new Registro_De_Eventos();
        }

        //devolvemos la instancia si existe
        return Instancia;

    }

    // metodo de registrar mensaje
    public void RegistrarMensaje(String nivel , String mensaje){

        //Obtenemos fecha y hora
        LocalDateTime fecha = LocalDateTime.now();

        //construimos el mensaje
        String registro = "[" + fecha + "] [" + nivel + "] " + mensaje;


        //Mostramos el mensaje
        System.out.println(registro);
    }

}
