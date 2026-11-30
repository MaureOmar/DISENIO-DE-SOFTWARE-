public class Main_Ejercicio_8 {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 08 | SINGLETON | 08 Refactorizacion Hacia Inyeccion De Dependencias ===");
        //El Main funciona como punto de composicion y obtiene la instancia unica.
        Pasarela_De_Pago_Ejercicio_8 pasarela1 = Pasarela_De_Pago_Ejercicio_8.getInstancia();
        Pasarela_De_Pago_Ejercicio_8 pasarela2 = Pasarela_De_Pago_Ejercicio_8.getInstancia();

        System.out.println("Ambas llamadas devuelven la misma instancia: " + (pasarela1 == pasarela2));

        //Los consumidores reciben la pasarela mediante sus constructores.
        Servicio_De_Cobro_Ejercicio_8 servicioReal = new Servicio_De_Cobro_Ejercicio_8(pasarela1);
        Reporte_De_Cobros_Ejercicio_8 reporteReal = new Reporte_De_Cobros_Ejercicio_8(pasarela2);

        servicioReal.confirmarCobro("COB-001", 2500.50);
        reporteReal.mostrarCantidadRegistrada();

        //Un doble de prueba permite verificar el consumidor sin usar la pasarela real.
        Servicio_De_Cobro_Ejercicio_8 servicioAislado = new Servicio_De_Cobro_Ejercicio_8(new Pasarela_Simulada());
        servicioAislado.confirmarCobro("COB-PRUEBA", 100);

        System.out.println("El consumidor aislado no modifica la pasarela real: "
                + (pasarela1.obtenerCantidadCobros() == 1));
    }

    //Simula una pasarela sin conexiones ni recursos externos.
    private static class Pasarela_Simulada implements Metodo_De_Pago_Ejercicio_8 {

        private int cobrosRegistrados;

        @Override
        public boolean registrarCobro(String concepto, double importe) {
            cobrosRegistrados++;
            return true;
        }

        @Override
        public int obtenerCantidadCobros() {
            return cobrosRegistrados;
        }
    }
}
