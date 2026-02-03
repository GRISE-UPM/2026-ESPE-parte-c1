package es.upm.grise.profundizacion.file;
import java.util.ArrayList;
import java.util.zip.CRC32;

// Enum para los tipos de archivo
enum FileType {
    PROPERTY,
    IMAGE
}

// Excepciones personalizadas requeridas
class InvalidContentException extends Exception {
    public InvalidContentException(String message) {
        super(message);
    }
}

class WrongFileTypeException extends Exception {
    public WrongFileTypeException(String message) {
        super(message);
    }
}

// Clase auxiliar FileUtils (relación de agregación)
class FileUtils {
    public long calculateCRC32(byte[] bytes) {
        CRC32 crc = new CRC32();
        crc.update(bytes);
        return crc.getValue();
    }
}

// Clase principal File
public class File {
    private ArrayList<Character> content;
    private FileType type;
    private String path;
    private FileUtils fileUtils;

    // Constructor
    public File(FileType type, String path) {
        this.type = type;
        this.path = path;
        this.content = new ArrayList<>(); // Inicializa vacío, no null
        this.fileUtils = new FileUtils();
    }

    public void addProperty(char[] newContent) throws InvalidContentException, WrongFileTypeException {
        if (newContent == null) {
            throw new InvalidContentException("El contenido no puede ser nulo.");
        }
        
        if (this.type == FileType.IMAGE) {
            throw new WrongFileTypeException("No se pueden agregar propiedades a un archivo de tipo IMAGE.");
        }

        for (char c : newContent) {
            this.content.add(c);
        }
    }

    public long getCRC32() {
        if (this.content.isEmpty()) {
            return 0;
        }

        byte[] bytes = new byte[this.content.size()];
        
        // Conversión de ArrayList<Character> a byte[]
        for (int i = 0; i < this.content.size(); i++) {
            char c = this.content.get(i);
            // Obtener el byte menos significativo enmascarando con 0xFF
            bytes[i] = (byte) (c & 0x00FF);
        }

        return fileUtils.calculateCRC32(bytes);
    }

    // Métodos presentes en el diagrama (stubs para completar el contrato de la clase)
    public void addImageBytes(char[] content) {
        // Implementación futura para IMAGE
    }

    public void removeContent(int numberChars) {
         // Lógica de remoción
    }

    public long getDiskSize() {
        return content.size(); 
    }
}