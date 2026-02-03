package es.upm.grise.profundizacion.file;

public class InvalidContentException extends Exception {
    public InvalidContentException() {
        super("El contenido no puede ser nulo.");
    }
}