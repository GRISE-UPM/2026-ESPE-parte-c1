package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class FileTest {
	
	@Test
    public void smokeTest() {
        File file = new File();
        assertNotNull(file);
    }
     @Test
    public void constructor_initializesEmptyContent() {
        File file = new File();
        assertNotNull(file.getContent());
        assertTrue(file.getContent().isEmpty());
    }

    @Test
    public void addProperty_addsContentCorrectly() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        char[] data = {'a', '=', '1'};
        file.addProperty(data);

        assertEquals(3, file.getContent().size());
        assertEquals('a', file.getContent().get(0));
        assertEquals('=', file.getContent().get(1));
        assertEquals('1', file.getContent().get(2));
    }

    @Test
    public void addProperty_nullContent_throwsException() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(null);
        });
    }

    @Test
    public void addProperty_imageFile_throwsException() {
        File file = new File();
        file.setType(FileType.IMAGE);

        char[] data = {'a', '=', '1'};

        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty(data);
        });
    }

    @Test
    public void getCRC32_emptyContent_returnsZero() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        long crc = file.getCRC32();
        assertEquals(0L, crc);
    }

    @Test
    public void getCRC32_withContent_returnsExpectedValue() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        char[] data = {'A', 'B', 'C'};
        file.addProperty(data);

        FileUtils utils = new FileUtils();
        utils.setCRC(12345L); // simulamos el CRC esperado

        long crc = file.getCRC32();
        assertEquals(12345L, crc);
    }
}
