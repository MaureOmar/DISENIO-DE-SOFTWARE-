public class Main_Observer_Ejercicio_05 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 05 | OBSERVER | Monitor de Sensores de Humos en Edificio Inteligente ===");
        //Se crean dos sensores distintos con sus propios observadores.
        SensorHumo_Ejercicio_05 sensorCocina = new SensorHumo_Ejercicio_05("S-01", "Cocina", 300.0);
        SensorHumo_Ejercicio_05 sensorDeposito = new SensorHumo_Ejercicio_05("S-02", "Deposito", 250.0);

        CentralEmergencias_Ejercicio_05 central = new CentralEmergencias_Ejercicio_05();
        SistemaRociadores_Ejercicio_05 rociadores = new SistemaRociadores_Ejercicio_05();
        Conserjeria_Ejercicio_05 conserjeria = new Conserjeria_Ejercicio_05();

        sensorCocina.registrarObservador(central);
        sensorCocina.registrarObservador(rociadores);
        sensorCocina.registrarObservador(conserjeria);

        sensorDeposito.registrarObservador(central);
        sensorDeposito.registrarObservador(conserjeria);

        //Concentracion normal: no se notifica.
        sensorCocina.actualizarConcentracion(120.0);
        //Concentracion peligroso: se activan todos los sistemas registrados.
        sensorCocina.actualizarConcentracion(450.0);

        sensorDeposito.actualizarConcentracion(310.0);

        //Se puede quitar un sistema de seguridad en cualquier momento.
        sensorCocina.eliminarObservador(conserjeria);
        sensorCocina.actualizarConcentracion(500.0);

        System.out.println("Rociadores activados: " + rociadores.isActivado());
        System.out.println("Observadores del sensor de cocina: " + sensorCocina.getCantidadObservadores());
    }
}
