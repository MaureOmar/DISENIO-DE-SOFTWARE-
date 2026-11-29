//Observador concreto: aviso por correo al usuario.
public class Notificador_Correo_Ejercicio_14 implements Observador_Producto_Ejercicio_14 {

    private final String correoUsuario;

    public Notificador_Correo_Ejercicio_14(String correoUsuario) {
        this.correoUsuario = correoUsuario;
    }

    @Override
    public void precioActualizado(String nombreProducto, double precioAnterior, double precioNuevo,
                                  double porcentajeDescuento) {
        System.out.println("[CORREO] " + correoUsuario + ": " + nombreProducto
                + " ahora cuesta " + precioNuevo + " con " + String.format("%.2f", porcentajeDescuento)
                + "% de descuento");
    }
}
