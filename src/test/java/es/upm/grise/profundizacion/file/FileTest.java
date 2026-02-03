package es.upm.grise.profundizacion.file;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class FileTest {

    private File file;

    @BeforeEach
    public void setUp() {
        file = new File();
    }

    @Test
    public void smokeTest() {}

    @Test
    public void testAddPropertySuccessfully() throws InvalidContentException, WrongFileTypeException {
        file.setType(FileType.PROPERTY);
        char[] content = {'K', 'E', 'Y', '=', 'V', 'A', 'L', 'U', 'E'};
        file.addProperty(content);
        List<Character> fileContent = file.getContent();
        assertEquals(9, fileContent.size());
        assertEquals('K', fileContent.get(0));
        assertEquals('E', fileContent.get(1));
    }

    @Test
    public void testAddPropertyThrowsInvalidContentException() {
        file.setType(FileType.PROPERTY);
        assertThrows(InvalidContentException.class, () -> file.addProperty(null));
    }

    @Test
    public void testAddPropertyThrowsWrongFileTypeException() {
        file.setType(FileType.IMAGE);
        char[] content = {'K', 'E', 'Y', '=', 'V', 'A', 'L', 'U', 'E'};
        assertThrows(WrongFileTypeException.class, () -> file.addProperty(content));
    }

    @Test
    public void testGetCRC32WithEmptyContent() {
        FileUtils fileUtils = new FileUtils();
        assertEquals(0L, file.getCRC32(fileUtils));
    }

    @Test
    public void testGetCRC32WithContent() {
        file.setType(FileType.PROPERTY);
        char[] content = {'T', 'E', 'S', 'T'};
        try {
            file.addProperty(content);
        } catch (Exception e) {
            fail("Exception should not be thrown");
        }
        FileUtils fileUtils = new FileUtils();
        fileUtils.setCRC(123456789L); // Mock CRC value
        assertEquals(123456789L, file.getCRC32(fileUtils));
    }
}
