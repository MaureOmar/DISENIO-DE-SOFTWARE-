//Creador concreto que construye exportadores CSV.
public class Creador_Exportador_CSV_Ejercicio_04 extends Creador_Exportador_Reporte_Ejercicio_04 {

    @Override
    protected Exportador_Reporte_Ejercicio_04 crearExportador() {
        return new Exportador_CSV_Ejercicio_04();
    }
}
