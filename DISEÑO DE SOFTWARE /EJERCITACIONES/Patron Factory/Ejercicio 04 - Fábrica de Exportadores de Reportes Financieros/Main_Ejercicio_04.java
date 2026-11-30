import java.math.BigDecimal;
import java.util.List;

public class Main_Ejercicio_04 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 04 | FACTORY METHOD | Fábrica de Exportadores de Reportes Financieros ===");
        Reporte_Financiero_Ejercicio_04 reporte = new Reporte_Financiero_Ejercicio_04(
                "Ingresos mensuales",
                List.of("Mes", "Ingresos", "Gastos"),
                List.of(
                        List.of(new BigDecimal("150000.00"), new BigDecimal("80000.00"), new BigDecimal("70000.00")),
                        List.of(new BigDecimal("175000.00"), new BigDecimal("92000.00"), new BigDecimal("83000.00"))));

        //El cliente solicita el producto mediante el metodo de fabrica del creador.
        Creador_Exportador_Reporte_Ejercicio_04 creadorPDF = new Creador_Exportador_PDF_Ejercicio_04();
        Exportador_Reporte_Ejercicio_04 exportadorPDF = creadorPDF.crearExportador(reporte);
        System.out.println("Formato: " + exportadorPDF.obtenerFormato());
        exportadorPDF.exportar(reporte);

        Creador_Exportador_Reporte_Ejercicio_04 creadorCSV = new Creador_Exportador_CSV_Ejercicio_04();
        Exportador_Reporte_Ejercicio_04 exportadorCSV = creadorCSV.crearExportador(reporte);
        System.out.println("Formato: " + exportadorCSV.obtenerFormato());
        exportadorCSV.exportar(reporte);
    }
}
