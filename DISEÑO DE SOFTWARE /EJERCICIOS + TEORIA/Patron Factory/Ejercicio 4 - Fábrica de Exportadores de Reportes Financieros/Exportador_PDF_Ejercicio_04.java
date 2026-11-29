import java.math.BigDecimal;

//Producto concreto que simula la exportacion a PDF.
public class Exportador_PDF_Ejercicio_04 implements Exportador_Reporte_Ejercicio_04 {

    @Override
    public void exportar(Reporte_Financiero_Ejercicio_04 reporte) {
        System.out.println("Generando PDF: " + reporte.getTitulo());
        System.out.println(String.join(" | ", reporte.getEncabezados()));

        for (java.util.List<BigDecimal> fila : reporte.getDatos()) {
            String valores = fila.stream().map(BigDecimal::toString).reduce((a, b) -> a + " | " + b).orElse("");
            System.out.println(valores);
        }
    }

    @Override
    public String obtenerFormato() {
        return "PDF";
    }
}
