package es.upm.grise.profundizacion.file;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FileTest {

    @Test
    void constructor_inicializa_content_vacio_y_no_null() {
        File f = new File();
        assertNotNull(f.getContent());
        assertTrue(f.getContent().isEmpty());
    }

    @Test
    void addProperty_con_null_lanza_InvalidContentException() {
        File f = new File();
        assertThrows(InvalidContentException.class, () -> f.addProperty(null));
    }

    @Test
    void addProperty_en_tipo_IMAGE_lanza_WrongFileTypeException() {
        File f = new File();
        f.setType(FileType.IMAGE);

        assertThrows(WrongFileTypeException.class, () -> f.addProperty("A=B".toCharArray()));
    }

    @Test
    void addProperty_concatena_el_contenido() {
        File f = new File();

        char[] a = "DATE=20250919".toCharArray();
        char[] b = "\nUSER=admin".toCharArray();

        f.addProperty(a);
        int sizeAfterA = f.getContent().size();

        f.addProperty(b);
        int sizeAfterB = f.getContent().size();

        assertEquals(a.length, sizeAfterA);
        assertEquals(a.length + b.length, sizeAfterB);
    }

    @Test
    void getCRC32_si_content_esta_vacio_retorna_0_aunque_FileUtils_tenga_otro_valor() {
        File f = new File();

        FileUtils fu = new FileUtils();
        fu.setCRC(999L);          // si se delegara indebidamente, devolvería 999
        f.setFileUtils(fu);

        assertEquals(0L, f.getCRC32());
    }

    @Test
    void getCRC32_si_content_no_esta_vacio_delega_en_FileUtils_y_retorna_su_valor() {
        File f = new File();

        FileUtils fu = new FileUtils();
        fu.setCRC(123456L);
        f.setFileUtils(fu);

        f.addProperty("A=B".toCharArray());

        assertEquals(123456L, f.getCRC32());
    }

    @Test
    void getCRC32_transforma_PROPERTY_a_UTF16_antes_de_calcular() {
        // Se usa un "spy" para capturar los bytes que File envía a FileUtils
        class SpyFileUtils extends FileUtils {
            byte[] lastBytes;

            @Override
            long calculateCRC32(byte[] bytes) {
                this.lastBytes = bytes;
                return super.calculateCRC32(bytes);
            }
        }

        File f = new File();
        f.setType(FileType.PROPERTY);

        SpyFileUtils spy = new SpyFileUtils();
        spy.setCRC(77L);
        f.setFileUtils(spy);

        f.addProperty(new char[]{'A'}); // 'A' = 0x0041 -> bytes [0x00, 0x41] en PROPERTY

        long crc = f.getCRC32();
        assertEquals(77L, crc);

        assertNotNull(spy.lastBytes);
        assertEquals(2, spy.lastBytes.length);
        assertEquals((byte) 0x00, spy.lastBytes[0]);
        assertEquals((byte) 0x41, spy.lastBytes[1]);
    }

    @Test
    void getCRC32_transforma_IMAGE_usando_solo_el_byte_menos_significativo() {
        class SpyFileUtils extends FileUtils {
            byte[] lastBytes;

            @Override
            long calculateCRC32(byte[] bytes) {
                this.lastBytes = bytes;
                return super.calculateCRC32(bytes);
            }
        }

        File f = new File();
        f.setType(FileType.IMAGE);

        SpyFileUtils spy = new SpyFileUtils();
        spy.setCRC(88L);
        f.setFileUtils(spy);

        // No se puede usar addProperty (debe fallar), así que se agrega directo al content.
        // Esto es coherente con su getter actual (devuelve la lista real).
        f.getContent().add((char) 0x01);
        f.getContent().add((char) 0xFF);

        long crc = f.getCRC32();
        assertEquals(88L, crc);

        assertNotNull(spy.lastBytes);
        assertEquals(2, spy.lastBytes.length);
        assertEquals((byte) 0x01, spy.lastBytes[0]);
        assertEquals((byte) 0xFF, spy.lastBytes[1]);
    }
}
