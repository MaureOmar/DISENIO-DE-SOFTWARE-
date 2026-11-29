import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

//Utilidades de seguridad utilizadas por los productos fiscales.
public final class Generador_Sello_Digital_Ejercicio_10 {

    private Generador_Sello_Digital_Ejercicio_10() {
    }

    //El escapado evita que datos externos modifiquen la estructura XML.
    public static String escaparXml(String texto) {
        if (texto == null) {
            return "";
        }

        String caracterAmpersand = "&";
        String entidadAmpersand = caracterAmpersand + "amp;";

        return texto.replace(caracterAmpersand, entidadAmpersand)
                .replace("<", caracterAmpersand + "lt;")
                .replace(">", caracterAmpersand + "gt;")
                .replace("\"", caracterAmpersand + "quot;")
                .replace("'", caracterAmpersand + "apos;");
    }

    public static String generarSelloDigital(String contenido) {
        try {
            MessageDigest algoritmo = MessageDigest.getInstance("SHA-256");
            byte[] resumen = algoritmo.digest(contenido.getBytes(StandardCharsets.UTF_8));
            StringBuilder sello = new StringBuilder();

            for (byte valor : resumen) {
                sello.append(String.format("%02x", valor));
            }

            return sello.toString();
        } catch (NoSuchAlgorithmException excepcion) {
            throw new IllegalStateException("SHA-256 no esta disponible en esta plataforma.", excepcion);
        }
    }
}
