//Creador concreto que construye importadores JSON.
public class Creador_Importador_JSON_Ejercicio_18 extends Creador_Importador_Base_Ejercicio_18 {

    @Override
    public Importador_Datos_Ejercicio_18 crearImportador() {
        return new Importador_JSON_Ejercicio_18();
    }
}
