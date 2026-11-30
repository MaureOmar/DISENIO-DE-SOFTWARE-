public class Terminal_Atencion_Ejercicio_17 {

    private final String nombreTerminal;

    public Terminal_Atencion_Ejercicio_17(String nombreTerminal) {
        if (nombreTerminal == null || nombreTerminal.isBlank()) {
            throw new IllegalArgumentException("El nombre de la terminal no puede estar vacio.");
        }

        this.nombreTerminal = nombreTerminal;
    }

    public int solicitarNumero() {
        return Generador_Numeros_Atencion_Ejercicio_17.getInstancia().generarNumero(nombreTerminal);
    }

    public Generador_Numeros_Atencion_Ejercicio_17 obtenerGenerador() {
        return Generador_Numeros_Atencion_Ejercicio_17.getInstancia();
    }
}
