public class Main_Observer_Ejercicio_01 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 01 | OBSERVER | Notificador de Cambio de Temperatura ===");
        //Se crea el sujeto y se registran los observadores.
        EstacionMeteorologica_Ejercicio_01 estacion = new EstacionMeteorologica_Ejercicio_01(18.0);

        PantallaPrincipal_Ejercicio_01 pantallaPrincipal = new PantallaPrincipal_Ejercicio_01("Sala 1");
        PantallaSecundaria_Ejercicio_01 pantallaSecundaria = new PantallaSecundaria_Ejercicio_01("Recepcion");

        estacion.suscribir(pantallaPrincipal);
        estacion.suscribir(pantallaSecundaria);

        //Cada cambio de temperatura notifica a las dos pantallas.
        estacion.actualizarTemperatura(21.5);
        estacion.actualizarTemperatura(24.0);

        //Se desuscribe una pantalla y ya no recibe notificaciones.
        estacion.desuscribir(pantallaSecundaria);
        estacion.actualizarTemperatura(26.3);

        System.out.println("Observadores activos: " + estacion.getCantidadObservadores());
    }
}
