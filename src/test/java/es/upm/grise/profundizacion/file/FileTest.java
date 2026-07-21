package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class FileTest {

    @Test
    void constructorCreatesEmptyContent() {
        File file = new File();
        assertNotNull(file.getContent());
        assertTrue(file.getContent().isEmpty());
    }

    @Test
    void addPropertyAddsCharacters() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        file.addProperty("ABC".toCharArray());

        assertEquals(3, file.getContent().size());
    }

    @Test
    void addPropertyNullThrowsException() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        assertThrows(
                InvalidContentException.class,
                () -> file.addProperty(null)
        );
    }

    @Test
    void imageCannotAddProperty() {
        File file = new File();
        file.setType(FileType.IMAGE);

        assertThrows(
                WrongFileTypeException.class,
                () -> file.addProperty("ABC".toCharArray())
        );
    }

    @Test
    void emptyContentReturnsZeroCRC() {
        File file = new File();

        assertEquals(0L, file.getCRC32());
    }

}