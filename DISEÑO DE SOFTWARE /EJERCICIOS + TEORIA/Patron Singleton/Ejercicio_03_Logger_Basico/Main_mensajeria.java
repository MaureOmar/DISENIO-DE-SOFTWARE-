public class Main_mensajeria {




        public static void main(String[] args) {

            Registro_De_Eventos logger = Registro_De_Eventos.getInstancia();

            logger.RegistrarMensaje("INFO", "Aplicación iniciada");
            logger.RegistrarMensaje("WARNING", "Memoria baja");
            logger.RegistrarMensaje("ERROR", "Error de conexión");
        }






}
