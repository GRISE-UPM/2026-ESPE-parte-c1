package es.upm.grise.profundizacion.file;

import java.util.ArrayList;
import java.util.List;

public class File {

    private FileType type;
    private List<Character> content;

    // Dependencia para el CRC (permite control en tests)
    private FileUtils fileUtils;

    /*
     * Constructor
     */
    public File() {
        this.type = FileType.PROPERTY;
        this.content = new ArrayList<>();
        this.fileUtils = new FileUtils();
    }

    /*
     * Inyección para pruebas (acceso de paquete, sin public)
     * Así el test puede controlar el CRC retornado por FileUtils.
     */
    void setFileUtils(FileUtils fileUtils) {
        this.fileUtils = fileUtils;
    }

    /*
     * Method to code / test
     */
    public void addProperty(char[] newcontent) {
        if (newcontent == null) {
            throw new InvalidContentException();
        }

        if (this.type == FileType.IMAGE) {
            throw new WrongFileTypeException();
        }

        for (char c : newcontent) {
            this.content.add(c);
        }
    }

    /*
     * Method to code / test
     */
    public long getCRC32() {
        // Regla: si está vacío -> 0 (calculateCRC32 no admite vacío)
        if (this.content.isEmpty()) {
            return 0L;
        }

        // Transformar content (ArrayList<Character>) a byte[]
        byte[] bytes = toByteArrayForCRC32();

        // Delegar en FileUtils
        return this.fileUtils.calculateCRC32(bytes);
    }

    private byte[] toByteArrayForCRC32() {
        // Según especificación:
        // PROPERTY -> caracteres Unicode UTF-16 (2 bytes por char)
        // IMAGE -> usar solo el byte menos significativo (0..255)
        if (this.type == FileType.PROPERTY) {
            byte[] bytes = new byte[this.content.size() * 2];
            int i = 0;

            for (Character ch : this.content) {
                char c = ch.charValue();
                bytes[i++] = (byte) ((c >>> 8) & 0xFF); // byte alto
                bytes[i++] = (byte) (c & 0xFF);         // byte bajo
            }

            return bytes;
        }

        // IMAGE
        byte[] bytes = new byte[this.content.size()];
        int i = 0;

        for (Character ch : this.content) {
            char c = ch.charValue();
            bytes[i++] = (byte) (c & 0xFF);
        }

        return bytes;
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
