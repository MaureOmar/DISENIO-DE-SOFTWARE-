//Logica de negocio: solicita el producto al creador y ejecuta la compresion.
public class Servicio_Compresion_Ejercicio_08 {

    private final Creador_Compresor_Ejercicio_08 creador;

    public Servicio_Compresion_Ejercicio_08(Creador_Compresor_Ejercicio_08 creador) {
        this.creador = creador;
    }

    public void comprimirArchivo(String nombreArchivo) {
        Compresor_Archivos_Ejercicio_08 compresor = creador.crearCompresor();
        System.out.println("Servicio utilizando formato: " + compresor.obtenerFormato());
        compresor.comprimir(nombreArchivo);
    }
}
