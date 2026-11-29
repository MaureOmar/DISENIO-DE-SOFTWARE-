//Clase que representa una cuenta bancaria y su perfil de riesgo.
public class Cuenta_Bancaria_Ejercicio_20 {

    private final String numeroCuenta;
    private final String tipoCuenta;
    private final Perfil_Riesgo_Cuenta_Ejercicio_20 perfilRiesgo;
    private double saldo;

    public Cuenta_Bancaria_Ejercicio_20(String numeroCuenta, String tipoCuenta, double saldo,
                                        Perfil_Riesgo_Cuenta_Ejercicio_20 perfilRiesgo) {
        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        this.saldo = saldo;
        this.perfilRiesgo = perfilRiesgo;
    }

    //Registra un departamento de cumplimiento en el perfil de riesgo de la cuenta.
    public void registrarObservador(Observador_Cuenta_Ejercicio_20 observador) {
        perfilRiesgo.registrarObservador(observador);
    }

    //Elimina un departamento de cumplimiento del perfil de riesgo.
    public void removerObservador(Observador_Cuenta_Ejercicio_20 observador) {
        perfilRiesgo.removerObservador(observador);
    }

    //Modifica el perfil de riesgo y dispara las notificaciones.
    public void actualizarPerfilRiesgo(Nivel_Riesgo_Cuenta_Ejercicio_20 nuevoNivel,
                                        int nuevoPuntaje, String motivo) {
        perfilRiesgo.actualizarRiesgo(nuevoNivel, nuevoPuntaje, motivo);
    }

    //Registra un movimiento en la cuenta.
    public void registrarMovimiento(double monto, String descripcion) {
        this.saldo += monto;
        System.out.println("Movimiento en la cuenta " + numeroCuenta + " | " + descripcion
                + " | Saldo actual: $" + saldo);
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public Perfil_Riesgo_Cuenta_Ejercicio_20 getPerfilRiesgo() {
        return perfilRiesgo;
    }
}
