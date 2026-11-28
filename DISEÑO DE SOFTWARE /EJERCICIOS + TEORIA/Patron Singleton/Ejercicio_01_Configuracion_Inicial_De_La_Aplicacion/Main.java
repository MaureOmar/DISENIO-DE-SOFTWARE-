public class Main {


    public static void main (String[] args){

        //solicito la instancia de configuracion
        Configuracion config1 = Configuracion.getInstancia();

        //vuelvo a solicitar la instancia
        Configuracion config2 = Configuracion.getInstancia();



        // Chekeo si ambas variables apuntan al mismo objeto.

        System.out.println(config1 == config2);
        System.out.println(config1.obtenerPropiedad("Idioma"));
        System.out.println(config1.obtenerPropiedad("tema"));

    }







}
