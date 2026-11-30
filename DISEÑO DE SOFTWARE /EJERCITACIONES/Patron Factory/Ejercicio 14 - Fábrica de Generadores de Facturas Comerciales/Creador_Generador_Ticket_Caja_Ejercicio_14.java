//Creador concreto para tickets simplificados de caja.
public class Creador_Generador_Ticket_Caja_Ejercicio_14 extends Creador_Generador_Comprobante_Ejercicio_14 {

    @Override
    protected Generador_Comprobante_Ejercicio_14 crearGenerador() {
        return new Generador_Ticket_Caja_Ejercicio_14();
    }
}
