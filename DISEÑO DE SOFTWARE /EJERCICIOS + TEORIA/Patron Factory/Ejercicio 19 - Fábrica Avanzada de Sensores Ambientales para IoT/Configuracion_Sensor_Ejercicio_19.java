//Configuracion de hardware validada para un sensor.
public class Configuracion_Sensor_Ejercicio_19 {

    private final String protocolo;
    private final String puerto;
    private final String direccionMemoria;
    private final int velocidadTransferencia;

    public Configuracion_Sensor_Ejercicio_19(String protocolo, String puerto,
                                            String direccionMemoria, int velocidadTransferencia) {
        if (protocolo == null || protocolo.isBlank()) {
            throw new IllegalArgumentException("El protocolo del sensor no puede estar vacio.");
        }

        if (puerto == null || puerto.isBlank()) {
            throw new IllegalArgumentException("El puerto del sensor no puede estar vacio.");
        }

        if (direccionMemoria == null || !direccionMemoria.matches("0x[0-9A-Fa-f]{2,4}")) {
            throw new IllegalArgumentException("La direccion de memoria debe tener formato hexadecimal.");
        }

        if (velocidadTransferencia <= 0) {
            throw new IllegalArgumentException("La velocidad de transferencia debe ser positiva.");
        }

        this.protocolo = protocolo;
        this.puerto = puerto;
        this.direccionMemoria = direccionMemoria;
        this.velocidadTransferencia = velocidadTransferencia;
    }

    public String getProtocolo() {
        return protocolo;
    }

    public String getPuerto() {
        return puerto;
    }

    public String getDireccionMemoria() {
        return direccionMemoria;
    }

    public int getVelocidadTransferencia() {
        return velocidadTransferencia;
    }
}
