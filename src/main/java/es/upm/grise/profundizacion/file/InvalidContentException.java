package es.upm.grise.profundizacion.file;

public class InvalidContentException extends RuntimeException {
    
    public InvalidContentException() {
        super();
    }

    public InvalidContentException(String message) {
        super(message);
    }
}
