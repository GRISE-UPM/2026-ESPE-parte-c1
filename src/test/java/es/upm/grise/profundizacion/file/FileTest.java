package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class FileTest {

    @Test
    public void smokeTest() {
        // Test vacío: solo comprueba que el entorno funciona
    }

    @Test
    public void testAddPropertyAddsContent() throws Exception {
        File file = new File();
        file.setType(FileType.PROPERTY);

        char[] content = {'A', '=', '1'};
        file.addProperty(content);

        assertEquals(3, file.getContent().size());
    }

    @Test
    public void testAddPropertyWithNullThrowsException() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        assertThrows(
            InvalidContentException.class,
            () -> file.addProperty(null)
        );
    }

    @Test
    public void testAddPropertyOnImageThrowsException() {
        File file = new File();
        file.setType(FileType.IMAGE);

        assertThrows(
            WrongFileTypeException.class,
            () -> file.addProperty(new char[]{'A'})
        );
    }

    @Test
    public void testGetCRC32EmptyContentReturnsZero() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        assertEquals(0L, file.getCRC32());
    }
}
