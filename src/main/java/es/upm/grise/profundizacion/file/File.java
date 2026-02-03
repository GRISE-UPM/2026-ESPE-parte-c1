package es.upm.grise.profundizacion.file;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
        if (newcontent == null) {
            throw new InvalidContentException("Content cannot be null");
        }
        if (type == FileType.IMAGE) {
            throw new WrongFileTypeException("Cannot add properties to an IMAGE file");
        }
        for (char c : newcontent) {
            content.add(c);
        }
    }

	/*
	 * Method to code / test
	 */
    public long getCRC32() {
        if (content.isEmpty()) {
            return 0L;
        }
        byte[] byteArray = new byte[content.size()];
        for (int i = 0; i < content.size(); i++) {
            byteArray[i] = (byte) content.get(i).charValue();
        }
        FileUtils fileUtils = new FileUtils();
        return fileUtils.calculateCRC32(byteArray);
    }
    
    
	/*
	 * Setters/getters
	 */
    public void setType(FileType type) {
    	
    	this.type = type;
    	
    }
    
    public FileType getType() {
    	return type;
    }
    
    public List<Character> getContent() {
    	
    	return content;
    	
    }
    
}
