import java.math.BigDecimal;
import java.util.List;

public class Main_Ejercicio_14 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 14 | FACTORY METHOD | Fábrica de Generadores de Facturas Comerciales ===");
        Datos_Factura_Ejercicio_14 datos = new Datos_Factura_Ejercicio_14(
                "FAC-2026-001",
                List.of("Curso de programacion", "Material de estudio"),
                List.of(new BigDecimal("85000.00"), new BigDecimal("12500.00")),
                new BigDecimal("19500.00"));

        //El producto se obtiene mediante el metodo de fabrica del creador.
        Creador_Generador_Comprobante_Ejercicio_14 creadorPDF = new Creador_Generador_Factura_PDF_Ejercicio_14();
        Generador_Comprobante_Ejercicio_14 facturaPDF = creadorPDF.crearGenerador(datos);
        System.out.println("Formato: " + facturaPDF.obtenerFormato());
        facturaPDF.emitir(datos);

        Creador_Generador_Comprobante_Ejercicio_14 creadorTicket = new Creador_Generador_Ticket_Caja_Ejercicio_14();
        Generador_Comprobante_Ejercicio_14 ticket = creadorTicket.crearGenerador(datos);
        System.out.println("Formato: " + ticket.obtenerFormato());
        ticket.emitir(datos);
    }
}
