//Creador concreto que construye exportadores PDF.
public class Creador_Exportador_PDF_Ejercicio_04 extends Creador_Exportador_Reporte_Ejercicio_04 {

    @Override
    protected Exportador_Reporte_Ejercicio_04 crearExportador() {
        return new Exportador_PDF_Ejercicio_04();
    }
}
