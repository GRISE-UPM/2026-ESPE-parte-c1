package es.upm.grise.profundizacion.file;

public class WrongFileTypeException extends RuntimeException {

    public WrongFileTypeException() {
        super();
    }

    public WrongFileTypeException(String message) {
        super(message);
    }

    public WrongFileTypeException(String message, Throwable cause) {
        super(message, cause);
    }

    public WrongFileTypeException(Throwable cause) {
        super(cause);
    }
}
