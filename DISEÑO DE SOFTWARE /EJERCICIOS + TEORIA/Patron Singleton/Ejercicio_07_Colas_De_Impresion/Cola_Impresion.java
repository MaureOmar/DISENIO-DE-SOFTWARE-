
import java.util.Queue;
import java.util.LinkedList;

public class Cola_Impresion {

    //creamos la instancia
    private static Cola_Impresion Instancia;

    //Declaramos un atributo
    private Queue<String> nombre;

    // creo constructor privado
    private Cola_Impresion(){
        //inicializamos la cola
        this.nombre = new LinkedList<>();
    }

    //Instanciamos
    public static Cola_Impresion getInstancia(){

        if(Instancia == null){
            Instancia = new Cola_Impresion();
        }

        return Instancia;
    }

    //funcion para agregar documentos a la cola
    public synchronized void encolarDocumento(String archivo, String autor){

        //creamos el documento con su nombre y autor
        String documento = archivo + " - Autor: " + autor;

        //agregamos el documento al final de la cola
        nombre.offer(documento);

        System.out.println("Documento agregado correctamente: " + documento);
    }

    //funcion para procesar la impresion
    public synchronized void procesarImpresion(){

        //validamos si la cola tiene documentos
        if(!nombre.isEmpty()){

            //obtenemos y eliminamos el primer documento
            String documento = nombre.poll();

            System.out.println("Imprimiendo documento: " + documento);
            System.out.println("Impresion finalizada correctamente.");

        }else{

            System.out.println("No hay documentos pendientes de impresion.");

        }
    }
}
