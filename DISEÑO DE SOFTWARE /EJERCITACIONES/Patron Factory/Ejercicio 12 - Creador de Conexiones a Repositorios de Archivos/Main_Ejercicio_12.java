public class Main_Ejercicio_12 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 12 | FACTORY METHOD | Creador de Conexiones a Repositorios de Archivos ===");
        //La preferencia del usuario decide que factoria se utiliza.
        Servicio_Archivos_Ejercicio_12 servicioLocal = new Servicio_Archivos_Ejercicio_12(
                new Creador_Almacenamiento_Local_Ejercicio_12("C:/Biblioteca/Documentos"));
        Servicio_Archivos_Ejercicio_12 servicioNube = new Servicio_Archivos_Ejercicio_12(
                new Creador_Almacenamiento_Nube_Ejercicio_12("https://nube.biblioteca.com"));

        servicioLocal.guardarArchivo("contrato.txt", "Contrato de prestamo");
        servicioNube.guardarArchivo("manual.pdf", "Manual de la biblioteca");

        System.out.println("Archivo local recuperado: " + servicioLocal.recuperarArchivo("contrato.txt"));
        System.out.println("Archivo en la nube recuperado: " + servicioNube.recuperarArchivo("manual.pdf"));
    }
}
