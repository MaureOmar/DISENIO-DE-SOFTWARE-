public class cache_main {


    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 04 | SINGLETON | 04 Cache Service ===");

        Cache cache = Cache.getInstancia();

     // LLamo las funciones/metodos al metodo principal

        cache.guardar("001", "Administrador");
        cache.guardar("002", "Cliente");

        System.out.println(cache.obtener("001"));

        cache.guardar("001", "Supervisor");

        System.out.println(cache.obtener("001"));

        cache.eliminar("002");

        System.out.println(cache.obtener("002"));
    }





}
