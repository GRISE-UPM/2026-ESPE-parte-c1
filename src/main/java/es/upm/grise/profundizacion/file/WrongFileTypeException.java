package es.upm.grise.profundizacion.file;

public class WrongFileTypeException extends Exception {
    public WrongFileTypeException() {
        super("No se puede añadir contenido a un archivo de tipo IMAGE.");
    }
}