package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Field;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class FileTest {

    // --- Helper: FileUtils que captura el byte[] que recibe ---
    static class RecordingFileUtils extends FileUtils {
        byte[] lastBytes;

        @Override
        long calculateCRC32(byte[] bytes) {
            this.lastBytes = bytes;
            return super.calculateCRC32(bytes);
        }
    }

    // --- Helper: inyectar FileUtils en File vía reflection ---
    private static void injectFileUtils(File file, FileUtils utils) {
        try {
            Field f = File.class.getDeclaredField("fileUtils");
            f.setAccessible(true);
            f.set(file, utils);
        } catch (Exception e) {
            throw new RuntimeException("Could not inject FileUtils via reflection", e);
        }
    }

    @Test
    @DisplayName("Constructor: content debe iniciar vacío y no null")
    public void constructor_initializesContent() {
        File file = new File();

        List<Character> content = file.getContent();
        assertNotNull(content, "content must not be null");
        assertTrue(content.isEmpty(), "content must start empty");
    }

    @Test
    @DisplayName("addProperty: debe hacer append del contenido")
    public void addProperty_appendsContent() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        file.addProperty("A=B".toCharArray());
        file.addProperty("C=D".toCharArray());

        // content debe ser "A=BC=D"
        StringBuilder sb = new StringBuilder();
        for (Character ch : file.getContent()) sb.append(ch);

        assertEquals("A=BC=D", sb.toString());
    }

    @Test
    @DisplayName("addProperty: si newcontent es null lanza InvalidContentException")
    public void addProperty_null_throwsInvalidContentException() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        assertThrows(InvalidContentException.class, () -> file.addProperty(null));
    }

    @Test
    @DisplayName("addProperty: si el tipo es IMAGE lanza WrongFileTypeException")
    public void addProperty_imageType_throwsWrongFileTypeException() {
        File file = new File();
        file.setType(FileType.IMAGE);

        assertThrows(WrongFileTypeException.class, () -> file.addProperty("X=Y".toCharArray()));
    }

    @Test
    @DisplayName("getCRC32: si content está vacío devuelve 0")
    public void getCRC32_empty_returnsZero() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        assertEquals(0L, file.getCRC32());
    }

    @Test
    @DisplayName("getCRC32: con contenido retorna lo que calcula FileUtils y convierte chars a bytes (MSB, LSB)")
    public void getCRC32_withContent_usesFileUtilsAndConvertsBytesCorrectly() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        // Inyectamos util que graba bytes
        RecordingFileUtils utils = new RecordingFileUtils();
        utils.setCRC(123456L); // valor simulado que debe devolver calculateCRC32
        injectFileUtils(file, utils);

        // contenido: "A" => char 0x0041 => bytes [0x00, 0x41]
        file.addProperty("A".toCharArray());

        long crc = file.getCRC32();
        assertEquals(123456L, crc, "getCRC32 must return the value from FileUtils.calculateCRC32");

        assertNotNull(utils.lastBytes, "FileUtils must receive a byte[]");
        assertArrayEquals(new byte[] { 0x00, 0x41 }, utils.lastBytes,
                "Each char must be converted to 2 bytes: MSB then LSB");
    }

    @Test
    @DisplayName("getCRC32: con dos chars genera byte[] de tamaño 4 (2 bytes por char)")
    public void getCRC32_twoChars_byteArraySizeIsDouble() {
        File file = new File();
        file.setType(FileType.PROPERTY);

        RecordingFileUtils utils = new RecordingFileUtils();
        utils.setCRC(99L);
        injectFileUtils(file, utils);

        file.addProperty("Hi".toCharArray()); // 2 chars

        long crc = file.getCRC32();
        assertEquals(99L, crc);

        assertNotNull(utils.lastBytes);
        assertEquals(4, utils.lastBytes.length, "byte[] length must be 2 * number_of_chars");
    }
}
