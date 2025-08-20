import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Clase que valida el contenido de un archivo.
 */
public class ValidadorArchivo {

    /**
     * Verifica que el archivo no esté vacío.
     * 
     * @param nombreArchivo Nombre del archivo.
     * @throws ArchivoVacioException si el archivo no tiene contenido.
     */
    public void verificarNoVacio(String nombreArchivo) throws ArchivoVacioException {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            if (br.readLine() == null) { // Si no hay líneas, está vacío
                throw new ArchivoVacioException("El archivo está vacío.");
            }
        } catch (IOException e) {
            System.out.println("❌ Error al validar el archivo: " + e.getMessage());
        }
    }
}
