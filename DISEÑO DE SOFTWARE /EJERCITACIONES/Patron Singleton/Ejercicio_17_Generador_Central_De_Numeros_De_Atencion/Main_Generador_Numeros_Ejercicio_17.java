import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main_Generador_Numeros_Ejercicio_17 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 17 | SINGLETON | 17 Generador Central De Numeros De Atencion ===");
        Terminal_Atencion_Ejercicio_17 terminalUno = new Terminal_Atencion_Ejercicio_17("Terminal 1");
        Terminal_Atencion_Ejercicio_17 terminalDos = new Terminal_Atencion_Ejercicio_17("Terminal 2");
        Terminal_Atencion_Ejercicio_17 terminalTres = new Terminal_Atencion_Ejercicio_17("Terminal 3");

        System.out.println("Las tres terminales utilizan el mismo generador: "
                + (terminalUno.obtenerGenerador() == terminalDos.obtenerGenerador()
                && terminalDos.obtenerGenerador() == terminalTres.obtenerGenerador()));

        List<Terminal_Atencion_Ejercicio_17> terminales = List.of(terminalUno, terminalDos, terminalTres);
        Set<Integer> numerosEntregados = new HashSet<>();

        //Se simulan mas de veinte solicitudes alternadas dentro del mismo proceso.
        for (int i = 1; i <= 21; i++) {
            Terminal_Atencion_Ejercicio_17 terminal = terminales.get((i - 1) % terminales.size());
            int numero = terminal.solicitarNumero();
            numerosEntregados.add(numero);
        }

        Generador_Numeros_Atencion_Ejercicio_17 generador = Generador_Numeros_Atencion_Ejercicio_17.getInstancia();
        List<Numero_Atencion_Ejercicio_17> historial = generador.obtenerHistorial();
        int ultimoNumero = generador.obtenerUltimoNumeroEmitido();
        int ultimoNumeroDespuesDeConsultar = generador.obtenerUltimoNumeroEmitido();

        System.out.println("Solicitudes realizadas: " + historial.size());
        System.out.println("Numeros consecutivos sin repeticiones: "
                + (numerosEntregados.size() == historial.size() && ultimoNumero == historial.size()));
        System.out.println("La consulta no incrementa el contador: "
                + (ultimoNumero == ultimoNumeroDespuesDeConsultar));
        System.out.println("Ultimo numero emitido: " + ultimoNumero);
        System.out.println("Terminal del ultimo numero: " + historial.get(historial.size() - 1).getTerminal());
        System.out.println("Historial de numeros entregados:");
        for (Numero_Atencion_Ejercicio_17 numero : historial) {
            System.out.println(numero.getNumero() + " - " + numero.getTerminal());
        }
    }
}
