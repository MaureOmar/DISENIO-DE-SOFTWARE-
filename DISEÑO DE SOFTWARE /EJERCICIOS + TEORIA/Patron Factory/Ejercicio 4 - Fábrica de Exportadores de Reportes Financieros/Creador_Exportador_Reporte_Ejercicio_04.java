//Creador base: el metodo plantilla valida los datos antes de crear el exportador.
public abstract class Creador_Exportador_Reporte_Ejercicio_04 {

    public final Exportador_Reporte_Ejercicio_04 crearExportador(Reporte_Financiero_Ejercicio_04 reporte) {
        if (reporte == null || !reporte.esValido()) {
            throw new IllegalArgumentException("El reporte contiene datos financieros invalidos.");
        }

        return crearExportador();
    }

    //Cada creador concreto decide que tipo de exportador construye.
    protected abstract Exportador_Reporte_Ejercicio_04 crearExportador();
}
