import java.math.BigDecimal;
import java.util.List;

//Producto concreto que simula la exportacion a una hoja CSV.
public class Exportador_CSV_Ejercicio_04 implements Exportador_Reporte_Ejercicio_04 {

    @Override
    public void exportar(Reporte_Financiero_Ejercicio_04 reporte) {
        System.out.println("Generando CSV: " + reporte.getTitulo());
        System.out.println(String.join(",", reporte.getEncabezados()));

        for (List<BigDecimal> fila : reporte.getDatos()) {
            String valores = fila.stream().map(BigDecimal::toString).reduce((a, b) -> a + "," + b).orElse("");
            System.out.println(valores);
        }
    }

    @Override
    public String obtenerFormato() {
        return "CSV";
    }
}
