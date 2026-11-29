//Interfaz Observer: recibe el aviso cuando el stock de un producto baja del umbral.
public interface Observador_Inventario_Ejercicio_04 {

    void stockBajo(Producto_Inventario_Ejercicio_04 producto, int cantidadRestante, int umbral);
}
