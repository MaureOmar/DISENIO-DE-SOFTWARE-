//Evento generado por el monitoreo de un servidor.
public class Evento_Servidor_Ejercicio_19 {

    private final Tipo_Recurso_Ejercicio_19 tipo;
    private final Severidad_Evento_Ejercicio_19 severidad;
    private final String nombreServidor;
    private final double valor;
    private final double umbral;
    private final String descripcion;

    public Evento_Servidor_Ejercicio_19(Tipo_Recurso_Ejercicio_19 tipo,
                                        Severidad_Evento_Ejercicio_19 severidad, String nombreServidor,
                                        double valor, double umbral, String descripcion) {
        this.tipo = tipo;
        this.severidad = severidad;
        this.nombreServidor = nombreServidor;
        this.valor = valor;
        this.umbral = umbral;
        this.descripcion = descripcion;
    }

    public Tipo_Recurso_Ejercicio_19 getTipo() {
        return tipo;
    }

    public Severidad_Evento_Ejercicio_19 getSeveridad() {
        return severidad;
    }

    public String getNombreServidor() {
        return nombreServidor;
    }

    public double getValor() {
        return valor;
    }

    public double getUmbral() {
        return umbral;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
