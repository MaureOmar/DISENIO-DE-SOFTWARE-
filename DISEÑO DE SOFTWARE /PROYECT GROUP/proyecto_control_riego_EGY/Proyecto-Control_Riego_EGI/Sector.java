
public class Sector {
    //atributos:
    private String nombre;
    private double consumo;
    private boolean estado;


    public Sector(String nombre, double consumo){
        this.nombre = nombre;
        this.consumo = consumo;
        this.estado = false;
    }

    //metodos:
    public String getNombre(){
        return this.nombre;
    }

    public double getConsumo(){
        return this.consumo;
    }

    public boolean isEstado(){
        return this.estado;
    }


    public void setEstado(boolean e){
        this.estado = e;
    }
}
