import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Clase que gestiona la escritura y lectura de archivos de texto.
 */
public class GestorDeArchivo {

    /**
     * Método que guarda contenido en un archivo de texto.
     * 
     * @param nombreArchivo Nombre del archivo.
     * @param contenido     Texto que se desea guardar.
     */
    public void guardar(String nombreArchivo, String contenido) {
        try (FileWriter writer = new FileWriter(nombreArchivo)) {
            writer.write(contenido);
            System.out.println("✅ Archivo guardado correctamente.");
        } catch (IOException e) {
            System.out.println("❌ Error al guardar el archivo: " + e.getMessage());
        }
    }

    /**
     * Método que lee el contenido de un archivo línea por línea.
     * 
     * @param nombreArchivo Nombre del archivo.
     * @return El contenido completo como un String.
     */
    public String leer(String nombreArchivo) {
        StringBuilder contenido = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                contenido.append(linea).append("\n");
            }
        } catch (IOException e) {
            System.out.println("❌ Error al leer el archivo: " + e.getMessage());
        }
        return contenido.toString();
    }
}
