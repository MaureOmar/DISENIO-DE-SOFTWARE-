//Creador concreto que construye un compresor ZIP.
public class Creador_Compresor_ZIP_Ejercicio_08 extends Creador_Compresor_Base_Ejercicio_08 {

    @Override
    public Compresor_Archivos_Ejercicio_08 crearCompresor() {
        return new Compresor_ZIP_Ejercicio_08();
    }
}
