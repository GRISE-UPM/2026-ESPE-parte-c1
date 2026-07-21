package es.upm.grise.profundizacion.file;

public class InvalidContentException extends RuntimeException {

    public InvalidContentException() {
        super("Content cannot be null.");
    }

}