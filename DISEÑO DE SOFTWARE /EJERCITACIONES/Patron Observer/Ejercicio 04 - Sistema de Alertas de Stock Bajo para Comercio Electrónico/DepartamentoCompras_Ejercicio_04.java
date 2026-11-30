//Observador concreto: departamento de compras.
public class DepartamentoCompras_Ejercicio_04 implements Observador_Inventario_Ejercicio_04 {

    @Override
    public void stockBajo(Producto_Inventario_Ejercicio_04 producto, int cantidadRestante, int umbral) {
        System.out.println("[COMPRAS] Reponer " + producto.getNombre() + " (codigo " + producto.getCodigo()
                + "). Stock actual: " + cantidadRestante + " | Umbral: " + umbral);
    }
}
