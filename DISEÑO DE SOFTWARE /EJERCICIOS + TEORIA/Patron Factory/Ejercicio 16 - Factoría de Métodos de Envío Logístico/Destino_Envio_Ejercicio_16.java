//Datos geograficos y de carga de una orden de envio.
public class Destino_Envio_Ejercicio_16 {

    private final double pesoKilogramos;
    private final int distanciaKilometros;
    private final String provincia;
    private final String ciudad;
    private final String codigoPostal;
    private final String sucursalRetiro;

    public Destino_Envio_Ejercicio_16(double pesoKilogramos, int distanciaKilometros,
                                     String provincia, String ciudad, String codigoPostal,
                                     String sucursalRetiro) {
        this.pesoKilogramos = pesoKilogramos;
        this.distanciaKilometros = distanciaKilometros;
        this.provincia = provincia;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
        this.sucursalRetiro = sucursalRetiro;
    }

    public double getPesoKilogramos() {
        return pesoKilogramos;
    }

    public int getDistanciaKilometros() {
        return distanciaKilometros;
    }

    public String getProvincia() {
        return provincia;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public String getSucursalRetiro() {
        return sucursalRetiro;
    }
}
