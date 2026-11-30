//Producto concreto que simula un ticket simplificado de caja.
public class Generador_Ticket_Caja_Ejercicio_14 implements Generador_Comprobante_Ejercicio_14 {

    @Override
    public void emitir(Datos_Factura_Ejercicio_14 datos) {
        System.out.println("TICKET " + datos.getIdentificador());
        System.out.println("------------------------------");

        for (int i = 0; i < datos.getConceptos().size(); i++) {
            System.out.println(datos.getConceptos().get(i) + " $" + datos.getPrecios().get(i));
        }

        System.out.println("TOTAL $" + datos.calcularTotal());
    }

    @Override
    public String obtenerFormato() {
        return "Ticket de caja";
    }
}
