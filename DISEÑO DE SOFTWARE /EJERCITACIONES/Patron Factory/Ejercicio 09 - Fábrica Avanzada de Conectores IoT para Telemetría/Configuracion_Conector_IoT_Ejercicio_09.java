//Configuracion validada que sera entregada a cada conector.
public class Configuracion_Conector_IoT_Ejercicio_09 {

    private final String protocolo;
    private final String direccionServidor;
    private final String credencialSegura;
    private final int tiempoEsperaMilisegundos;

    public Configuracion_Conector_IoT_Ejercicio_09(String protocolo, String direccionServidor,
                                                  String credencialSegura, int tiempoEsperaMilisegundos) {
        if (protocolo == null || protocolo.isBlank()) {
            throw new IllegalArgumentException("El protocolo no puede estar vacio.");
        }

        if (direccionServidor == null || direccionServidor.isBlank()) {
            throw new IllegalArgumentException("La direccion del servidor no puede estar vacia.");
        }

        if (credencialSegura == null || credencialSegura.length() < 8) {
            throw new IllegalArgumentException("La credencial debe tener al menos ocho caracteres.");
        }

        if (tiempoEsperaMilisegundos < 100 || tiempoEsperaMilisegundos > 60_000) {
            throw new IllegalArgumentException("El tiempo de espera debe estar entre 100 y 60000 ms.");
        }

        this.protocolo = protocolo;
        this.direccionServidor = direccionServidor;
        this.credencialSegura = credencialSegura;
        this.tiempoEsperaMilisegundos = tiempoEsperaMilisegundos;
    }

    public String getProtocolo() {
        return protocolo;
    }

    public String getDireccionServidor() {
        return direccionServidor;
    }

    public String getCredencialSegura() {
        return credencialSegura;
    }

    public int getTiempoEsperaMilisegundos() {
        return tiempoEsperaMilisegundos;
    }
}
