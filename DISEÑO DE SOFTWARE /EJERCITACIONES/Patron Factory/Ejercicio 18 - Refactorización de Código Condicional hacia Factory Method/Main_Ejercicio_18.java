public class Main_Ejercicio_18 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 18 | FACTORY METHOD | Refactorización de Código Condicional hacia Factory Method ===");
        //El Main elimina los condicionales y selecciona creadores especializados.
        Servicio_Importacion_Ejercicio_18 servicioCSV = new Servicio_Importacion_Ejercicio_18(
                new Creador_Importador_CSV_Ejercicio_18());
        Servicio_Importacion_Ejercicio_18 servicioXML = new Servicio_Importacion_Ejercicio_18(
                new Creador_Importador_XML_Ejercicio_18());
        Servicio_Importacion_Ejercicio_18 servicioJSON = new Servicio_Importacion_Ejercicio_18(
                new Creador_Importador_JSON_Ejercicio_18());

        System.out.println("CSV: " + servicioCSV.importarContenido("Omar, Sandra, Carlos"));
        System.out.println("XML: " + servicioXML.importarContenido(
                "<datos><nombre>Omar</nombre><ciudad>Mendoza</ciudad></datos>"));
        System.out.println("JSON: " + servicioJSON.importarContenido(
                "{\"nombre\":\"Omar\",\"ciudad\":\"Mendoza\",\"rol\":\"Docente\"}"));
    }
}
