//Creador especializado que solo produce componentes de escritorio.
public class Creador_Modo_Escritorio_Ejercicio_17 extends Creador_Componentes_Interfaz_Ejercicio_17 {

    @Override
    public Componente_Interfaz_Ejercicio_17 crearComponente(
            Tipo_Componente_Interfaz_Ejercicio_17 tipo) {
        if (tipo == Tipo_Componente_Interfaz_Ejercicio_17.BOTON) {
            return new Boton_Escritorio_Ejercicio_17("Iniciar sesion");
        }

        return new Etiqueta_Escritorio_Ejercicio_17("Bienvenido al sistema");
    }
}
