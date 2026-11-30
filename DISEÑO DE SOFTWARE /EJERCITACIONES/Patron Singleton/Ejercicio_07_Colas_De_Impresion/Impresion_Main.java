
public class Impresion_Main {

    public static void main(String[] args) {
    System.out.println("=== EJERCICIO 07 | SINGLETON | 07 Colas De Impresion ===");

        //solicitamos la instancia unica
        Cola_Impresion Impresora = Cola_Impresion.getInstancia();

        //agregamos documentos a la cola
        Impresora.encolarDocumento("Informe.pdf", "Omar");
        Impresora.encolarDocumento("Factura.docx", "Carlos");
        Impresora.encolarDocumento("Contrato.pdf", "Maria");

        //procesamos los documentos en orden de llegada
        Impresora.procesarImpresion();
        Impresora.procesarImpresion();
        Impresora.procesarImpresion();

        //intentamos procesar cuando la cola esta vacia
        Impresora.procesarImpresion();

        //comprobamos el patron Singleton
        Cola_Impresion Impresora2 = Cola_Impresion.getInstancia();

        if (Impresora == Impresora2) {
            System.out.println("Ambas variables apuntan a la misma instancia.");
        } else {
            System.out.println("Las instancias son diferentes.");
        }
    }
}
