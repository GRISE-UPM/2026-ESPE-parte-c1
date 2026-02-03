package es.upm.grise.profundizacion.file;

import java.util.ArrayList;
import java.util.List;

public class File {

    private FileType type;
    private List<Character> content;

    /*
     * Constructor
     */
    public File() {
        // content debe estar vacío, pero NO null
        this.content = new ArrayList<>();
    }

    /*
     * Method to code / test
     */
    public void addProperty(char[] content)
            throws InvalidContentException, WrongFileTypeException {

        // Si content es null → excepción
        if (content == null) {
            throw new InvalidContentException("Content cannot be null");
        }

        // Si el tipo es IMAGE → excepción
        if (type == FileType.IMAGE) {
            throw new WrongFileTypeException("Cannot add property to IMAGE file");
        }

        // Añadir el contenido carácter a carácter
        for (char c : content) {
            this.content.add(c);
        }
    }

    /*
     * Method to code / test
     */
    public long getCRC32() {

        // Si content está vacío → devolver 0
        if (content.isEmpty()) {
            return 0L;
        }

        // Convertir List<Character> → byte[]
        byte[] bytes = new byte[content.size()];

        for (int i = 0; i < content.size(); i++) {
            char c = content.get(i);
            bytes[i] = (byte) (c & 0xFF); // byte menos significativo
        }

        return new FileUtils().calculateCRC32(bytes);
    }

    /*
     * Setters/getters
     */
    public void setType(FileType type) {
        this.type = type;
    }

    public List<Character> getContent() {
        return content;
    }
}
