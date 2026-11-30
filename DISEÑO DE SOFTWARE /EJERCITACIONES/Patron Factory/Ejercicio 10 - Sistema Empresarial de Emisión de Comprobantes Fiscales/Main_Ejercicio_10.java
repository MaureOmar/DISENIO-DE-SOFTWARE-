import java.math.BigDecimal;
import java.util.List;

public class Main_Ejercicio_10 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 10 | FACTORY METHOD | Sistema Empresarial de Emisión de Comprobantes Fiscales ===");
        Contexto_Comprobante_Fiscal_Ejercicio_10 contextoArgentina =
                new Contexto_Comprobante_Fiscal_Ejercicio_10(
                        Jurisdiccion_Fiscal_Ejercicio_10.ARGENTINA,
                        "20301234567",
                        "Biblioteca Central SA",
                        new BigDecimal("125000.00"),
                        "ARS",
                        List.of("Compra de libros", "Material pedagogico"));

        Contexto_Comprobante_Fiscal_Ejercicio_10 contextoMexico =
                new Contexto_Comprobante_Fiscal_Ejercicio_10(
                        Jurisdiccion_Fiscal_Ejercicio_10.MEXICO,
                        "ABC010101XYZ",
                        "Universidad de Mendoza",
                        new BigDecimal("85000.00"),
                        "MXN",
                        List.of("Suscripcion anual"));

        Creador_Comprobante_Fiscal_Ejercicio_10 creadorArgentina =
                new Creador_Comprobante_Fiscal_Argentina_Ejercicio_10();
        Creador_Comprobante_Fiscal_Ejercicio_10 creadorMexico =
                new Creador_Comprobante_Fiscal_Mexico_Ejercicio_10();

        Comprobante_Fiscal_Ejercicio_10 comprobanteArgentina = creadorArgentina.crearComprobante(contextoArgentina);
        Comprobante_Fiscal_Ejercicio_10 comprobanteMexico = creadorMexico.crearComprobante(contextoMexico);

        System.out.println("Comprobante: " + comprobanteArgentina.obtenerJurisdiccion()
                + " | codigo: " + comprobanteArgentina.obtenerCodigoAutorizacion()
                + " | validado: " + comprobanteArgentina.estaValidado());
        System.out.println("Sello digital: " + comprobanteArgentina.obtenerSelloDigital());
        System.out.println("Comprobante: " + comprobanteMexico.obtenerJurisdiccion()
                + " | codigo: " + comprobanteMexico.obtenerCodigoAutorizacion()
                + " | validado: " + comprobanteMexico.estaValidado());

        Contexto_Comprobante_Fiscal_Ejercicio_10 contextoInvalido =
                new Contexto_Comprobante_Fiscal_Ejercicio_10(
                        Jurisdiccion_Fiscal_Ejercicio_10.ARGENTINA,
                        "<inyeccion>",
                        "Empresa sin datos",
                        BigDecimal.ZERO,
                        "ARS",
                        List.of());

        try {
            creadorArgentina.crearComprobante(contextoInvalido);
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Solicitud rechazada: " + excepcion.getMessage());
        }
    }
}
