public class Main_mensajeria {




        public static void main(String[] args) {
        System.out.println("=== EJERCICIO 03 | SINGLETON | 03 Logger Basico ===");

            Registro_De_Eventos logger = Registro_De_Eventos.getInstancia();

            logger.RegistrarMensaje("INFO", "Aplicación iniciada");
            logger.RegistrarMensaje("WARNING", "Memoria baja");
            logger.RegistrarMensaje("ERROR", "Error de conexión");
        }






}
