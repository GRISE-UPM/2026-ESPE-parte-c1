package es.upm.grise.profundizacion.file;

import java.util.ArrayList;
import java.util.List;

public class File {

    private FileType type;
    private List<Character> content;

    public File() {
        this.content = new ArrayList<>();
    }

    public void addProperty(char[] newContent) throws InvalidContentException, WrongFileTypeException {
        if (newContent == null) {
            throw new InvalidContentException();
        }

        if (this.type == FileType.IMAGE) {
            throw new WrongFileTypeException();
        }

        for (char c : newContent) {
            content.add(c);
        }
    }

    public long getCRC32() {
        if (content.isEmpty()) {
            return 0L;
        }

        byte[] byteArray = new byte[content.size()];
        for (int i = 0; i < content.size(); i++) {
            byteArray[i] = (byte) content.get(i).charValue();
        }

        // CAMBIO IMPORTANTE: Usamos el método auxiliar getFileUtils()
        // en lugar de 'new FileUtils()' directamente.
        FileUtils fileUtils = getFileUtils(); 
        return fileUtils.calculateCRC32(byteArray);
    }

    // Método protegido necesario para poder hacer Mocking en los tests
    protected FileUtils getFileUtils() {
        return new FileUtils();
    }
    
    public void setType(FileType type) {
        this.type = type;
    }
    
    public List<Character> getContent() {
        return content;
    }
}