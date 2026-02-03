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
        this.content = new ArrayList<>();
    }

	/*
	 * Method to code / test
	 */
    public void addProperty(char[] newcontent) throws InvalidContentException, WrongFileTypeException {
        // Validar que newcontent no sea null
        if (newcontent == null) {
            throw new InvalidContentException("Content cannot be null");
        }
        
        // Validar que el tipo de archivo no sea IMAGE
        if (this.type == FileType.IMAGE) {
            throw new WrongFileTypeException("Cannot add property to IMAGE file type");
        }
        
        // Añadir newcontent al content existente
        for (char c : newcontent) {
            this.content.add(c);
        }
    }

	/*
	 * Method to code / test
	 */
    public long getCRC32() {
        // Si content está vacío, devolver 0
        if (this.content == null || this.content.isEmpty()) {
            return 0L;
        }
        
        // Convertir ArrayList<Character> a byte[]
        byte[] bytes = new byte[this.content.size()];
        for (int i = 0; i < this.content.size(); i++) {
            // Usar solo el byte menos significativo (valores entre 0-255)
            bytes[i] = (byte) this.content.get(i).charValue();
        }
        
        // Calcular y devolver el CRC32 usando FileUtils
        FileUtils fileUtils = new FileUtils();
        return fileUtils.calculateCRC32(bytes);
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
