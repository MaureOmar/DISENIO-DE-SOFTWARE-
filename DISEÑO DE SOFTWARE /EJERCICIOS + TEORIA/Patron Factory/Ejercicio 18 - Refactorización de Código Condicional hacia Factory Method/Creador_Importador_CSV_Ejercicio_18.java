//Creador concreto que construye importadores CSV.
public class Creador_Importador_CSV_Ejercicio_18 extends Creador_Importador_Base_Ejercicio_18 {

    @Override
    public Importador_Datos_Ejercicio_18 crearImportador() {
        return new Importador_CSV_Ejercicio_18();
    }
}
