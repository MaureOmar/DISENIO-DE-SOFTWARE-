public class Main_Ejercicio_02 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 02 | FACTORY METHOD | Creador de Conexiones a Motores de Base de Datos ===");
        //La eleccion del creador se separa de la logica que utiliza la conexion.
        Creador_Conexion_Ejercicio_02 creadorSQLite = new Creador_Conexion_SQLite_Ejercicio_02("biblioteca.db");
        Creador_Conexion_Ejercicio_02 creadorPostgreSQL = new Creador_Conexion_PostgreSQL_Ejercicio_02(
                "localhost", 5432, "biblioteca", "omar");

        Servicio_Administracion_Base_Datos_Ejercicio_02 servicioSQLite =
                new Servicio_Administracion_Base_Datos_Ejercicio_02(creadorSQLite);
        Servicio_Administracion_Base_Datos_Ejercicio_02 servicioPostgreSQL =
                new Servicio_Administracion_Base_Datos_Ejercicio_02(creadorPostgreSQL);

        servicioSQLite.probarConexion("SELECT * FROM libros");
        servicioPostgreSQL.probarConexion("SELECT * FROM socios");
    }
}
