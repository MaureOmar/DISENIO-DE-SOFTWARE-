public class Configuracion_Biblioteca_Ejercicio_11 {

    //La instancia estatica y final mantiene una sola configuracion en el proceso.
    private static final Configuracion_Biblioteca_Ejercicio_11 Instancia = new Configuracion_Biblioteca_Ejercicio_11();

    private String nombreBiblioteca;
    private int maximoLibrosPorSocio;
    private int plazoDevolucionDias;

    //El constructor privado impide instanciar la configuracion desde los modulos.
    private Configuracion_Biblioteca_Ejercicio_11() {
        nombreBiblioteca = "Biblioteca Central";
        maximoLibrosPorSocio = 3;
        plazoDevolucionDias = 7;
    }

    public static Configuracion_Biblioteca_Ejercicio_11 getInstancia() {
        return Instancia;
    }

    public String getNombreBiblioteca() {
        return nombreBiblioteca;
    }

    public void setNombreBiblioteca(String nombreBiblioteca) {
        if (nombreBiblioteca == null || nombreBiblioteca.isBlank()) {
            throw new IllegalArgumentException("El nombre de la biblioteca no puede estar vacio.");
        }

        this.nombreBiblioteca = nombreBiblioteca;
    }

    public int getMaximoLibrosPorSocio() {
        return maximoLibrosPorSocio;
    }

    public void setMaximoLibrosPorSocio(int maximoLibrosPorSocio) {
        if (maximoLibrosPorSocio <= 0) {
            throw new IllegalArgumentException("El maximo de libros debe ser mayor que cero.");
        }

        this.maximoLibrosPorSocio = maximoLibrosPorSocio;
    }

    public int getPlazoDevolucionDias() {
        return plazoDevolucionDias;
    }

    public void setPlazoDevolucionDias(int plazoDevolucionDias) {
        if (plazoDevolucionDias <= 0) {
            throw new IllegalArgumentException("El plazo de devolucion debe ser mayor que cero.");
        }

        this.plazoDevolucionDias = plazoDevolucionDias;
    }
}
