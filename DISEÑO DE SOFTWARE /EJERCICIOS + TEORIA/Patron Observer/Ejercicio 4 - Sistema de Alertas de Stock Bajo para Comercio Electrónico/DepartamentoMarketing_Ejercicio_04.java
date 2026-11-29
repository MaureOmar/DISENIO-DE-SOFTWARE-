//Observador concreto: departamento de marketing.
public class DepartamentoMarketing_Ejercicio_04 implements Observador_Inventario_Ejercicio_04 {

    @Override
    public void stockBajo(Producto_Inventario_Ejercicio_04 producto, int cantidadRestante, int umbral) {
        System.out.println("[MARKETING] Activar promocion urgente para " + producto.getNombre()
                + ". Quedan " + cantidadRestante + " unidades.");
    }
}
