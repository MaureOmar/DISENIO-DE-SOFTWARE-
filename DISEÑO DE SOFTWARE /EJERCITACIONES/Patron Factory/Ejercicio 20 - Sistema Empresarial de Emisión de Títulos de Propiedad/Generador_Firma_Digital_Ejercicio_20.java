import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

//Utilidad criptografica que genera la firma digital del titulo.
public final class Generador_Firma_Digital_Ejercicio_20 {

    private Generador_Firma_Digital_Ejercicio_20() {
    }

    public static String generar(String contenido) {
        try {
            MessageDigest algoritmo = MessageDigest.getInstance("SHA-256");
            byte[] huella = algoritmo.digest(contenido.getBytes(java.nio.charset.StandardCharsets.UTF_8));

            StringBuilder firma = new StringBuilder();
            for (byte octeto : huella) {
                firma.append(String.format("%02x", octeto));
            }

            return firma.toString();
        } catch (NoSuchAlgorithmException excepcion) {
            throw new IllegalStateException("El algoritmo SHA-256 no esta disponible.", excepcion);
        }
    }
}
