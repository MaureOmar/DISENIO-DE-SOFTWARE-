import java.util.HashMap;
import java.util.Map;

//Observador concreto: servicio de estadisticas del inventario.
public class Servicio_Estadisticas_Ejercicio_18 implements Observador_Inventario_Ejercicio_18 {

    private final Map<String, Integer> movimientosPorProducto = new HashMap<>();

    @Override
    public void inventarioModificado(Evento_Inventario_Ejercicio_18 evento) {
        movimientosPorProducto.put(evento.getCodigoProducto(),
                movimientosPorProducto.getOrDefault(evento.getCodigoProducto(), 0) + 1);

        System.out.println("[ESTADISTICAS] " + evento.getNombreProducto() + " | Evento: "
                + evento.getTipo() + " | Stock restante: " + evento.getStockResultante()
                + " | Movimientos: " + movimientosPorProducto.get(evento.getCodigoProducto()));
    }

    public int getMovimientos(String codigoProducto) {
        return movimientosPorProducto.getOrDefault(codigoProducto, 0);
    }
}
