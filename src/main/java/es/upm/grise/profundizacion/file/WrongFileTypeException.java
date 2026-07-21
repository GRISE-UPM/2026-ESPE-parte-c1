package es.upm.grise.profundizacion.file;

public class WrongFileTypeException extends RuntimeException {

    public WrongFileTypeException() {
        super("Operation not allowed for IMAGE files.");
    }

}