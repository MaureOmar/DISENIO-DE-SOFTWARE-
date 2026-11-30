import java.math.BigDecimal;
import java.util.List;

//Contiene los datos tabulares que sera posible exportar.
public class Reporte_Financiero_Ejercicio_04 {

    private final String titulo;
    private final List<String> encabezados;
    private final List<List<BigDecimal>> datos;

    public Reporte_Financiero_Ejercicio_04(String titulo, List<String> encabezados,
                                          List<List<BigDecimal>> datos) {
        this.titulo = titulo;
        this.encabezados = List.copyOf(encabezados);
        this.datos = datos.stream().map(List::copyOf).toList();
    }

    public String getTitulo() {
        return titulo;
    }

    public List<String> getEncabezados() {
        return encabezados;
    }

    public List<List<BigDecimal>> getDatos() {
        return datos;
    }

    //La validacion se mantiene en el dominio del reporte.
    public boolean esValido() {
        if (titulo == null || titulo.isBlank() || encabezados.isEmpty() || datos.isEmpty()) {
            return false;
        }

        for (List<BigDecimal> fila : datos) {
            if (fila.size() != encabezados.size()) {
                return false;
            }

            for (BigDecimal monto : fila) {
                if (monto == null || monto.signum() < 0) {
                    return false;
                }
            }
        }

        return true;
    }
}
