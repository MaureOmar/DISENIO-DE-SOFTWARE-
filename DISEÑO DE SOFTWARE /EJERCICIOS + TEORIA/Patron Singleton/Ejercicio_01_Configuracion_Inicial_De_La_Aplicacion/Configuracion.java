// importo HasMap para ir catalogando más rápido como atajo el menu de configuraciones.

import java.util.HashMap;

public class Configuracion {
//Atributos de configuracion
   private static Configuracion instancia;


    // El primer String representa el tipo de claves.
    // El segundo String representa el tipo de valores.
//Atributo de propiedades
  private  HashMap <String, String> propiedades = new HashMap<>();

  //Constructor
 private  Configuracion(){
     //inicialio el HasMap vacio
     propiedades = new HashMap<>();
     propiedades.put("Idioma", "español");
     propiedades.put("tema","oscuro");
     propiedades.put("version","1.0");


 }

  //metodo que corrobora si existe la instancia si no exite la crea.
    public static Configuracion getInstancia(){

     //si todavia no existe una , la crea.
        if(instancia == null){
            instancia = new Configuracion();
        }
     return instancia;
    }


    //Devuelve el valor asociaod a una clave.
    public String obtenerPropiedad(String clave){
      return propiedades.get(clave);
    }
}

