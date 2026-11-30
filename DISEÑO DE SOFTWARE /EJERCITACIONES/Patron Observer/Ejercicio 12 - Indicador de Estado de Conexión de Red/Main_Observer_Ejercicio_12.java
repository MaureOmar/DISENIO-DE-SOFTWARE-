public class Main_Observer_Ejercicio_12 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 12 | OBSERVER | Indicador de Estado de Conexión de Red ===");
        MonitorConexion_Ejercicio_12 monitor = new MonitorConexion_Ejercicio_12();

        //El icono y el texto se actualizan solos, sin consultar el monitor.
        Icono_Conexion_Ejercicio_12 icono = new Icono_Conexion_Ejercicio_12();
        Texto_Estado_Conexion_Ejercicio_12 texto = new Texto_Estado_Conexion_Ejercicio_12();

        monitor.registrarObservador(icono);
        monitor.registrarObservador(texto);

        monitor.cambiarEstado(Estado_Conexion_Ejercicio_12.CONECTADA);
        monitor.cambiarEstado(Estado_Conexion_Ejercicio_12.INTERMITENTE);
        monitor.cambiarEstado(Estado_Conexion_Ejercicio_12.DESCONECTADA);

        //Un indicador puede dejar de actualizarse.
        monitor.removerObservador(icono);
        monitor.cambiarEstado(Estado_Conexion_Ejercicio_12.CONECTADA);

        System.out.println("Icono actual: " + icono.getSimbolo());
        System.out.println("Texto actual: " + texto.getDescripcion());
    }
}
