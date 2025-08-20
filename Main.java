/**
 * Clase principal que prueba la funcionalidad del gestor y validador de archivos.
 */
public class Main {
    public static void main(String[] args) {
        GestorDeArchivo gestor = new GestorDeArchivo();
        ValidadorArchivo validador = new ValidadorArchivo();

        String nombreArchivo = "miArchivo.txt";
        String contenido = "Hola, este es el contenido de prueba.\nSegunda línea.";

        // 1. Guardar contenido en el archivo
        gestor.guardar(nombreArchivo, contenido);

        // 2. Leer el contenido del archivo
        String textoLeido = gestor.leer(nombreArchivo);
        System.out.println("\n📖 Contenido leído del archivo:");
        System.out.println(textoLeido);

        // 3. Verificar si el archivo está vacío usando la excepción personalizada
        try {
            validador.verificarNoVacio(nombreArchivo);
            System.out.println("✅ El archivo tiene contenido.");
        } catch (ArchivoVacioException ave) {
            System.out.println("⚠️ Error: " + ave.getMessage());
        }
    }
}
