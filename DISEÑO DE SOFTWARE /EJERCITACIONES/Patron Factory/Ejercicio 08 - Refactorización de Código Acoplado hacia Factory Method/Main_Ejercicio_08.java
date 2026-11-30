public class Main_Ejercicio_08 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 08 | FACTORY METHOD | Refactorización de Código Acoplado hacia Factory Method ===");
        //El Main elimina los condicionales y selecciona un creador especializado.
        Servicio_Compresion_Ejercicio_08 servicioZIP = new Servicio_Compresion_Ejercicio_08(
                new Creador_Compresor_ZIP_Ejercicio_08());
        Servicio_Compresion_Ejercicio_08 servicioTAR = new Servicio_Compresion_Ejercicio_08(
                new Creador_Compresor_TAR_Ejercicio_08());
        Servicio_Compresion_Ejercicio_08 servicioGZ = new Servicio_Compresion_Ejercicio_08(
                new Creador_Compresor_GZ_Ejercicio_08());

        servicioZIP.comprimirArchivo("biblioteca.zip");
        servicioTAR.comprimirArchivo("biblioteca.tar");
        servicioGZ.comprimirArchivo("biblioteca.gz");
    }
}
