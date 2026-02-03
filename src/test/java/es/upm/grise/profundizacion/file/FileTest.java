package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FileTest {
    
    File file;
    
    @BeforeEach
    public void setUp() {
        // Se ejecuta antes de cada test para tener una instancia limpia
        file = new File();
    }

    // Test básico de integración (Smoke Test)
    @Test
    public void smokeTest() {
        assertNotNull(file);
    }

    // REQUISITO: content deberá estar vacío, pero no null
    @Test
    public void testConstructor_ContentShouldBeEmptyButNotNULL() {
        assertNotNull(file.getContent(), "La lista de contenido no debe ser null");
        assertTrue(file.getContent().isEmpty(), "La lista de contenido debe estar vacía al inicio");
    }

    // REQUISITO: Si newcontent es null, se lanzará una InvalidContentException
    @Test
    public void testAddProperty_NullContent_ThrowsInvalidContentException() {
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(null);
        });
    }

    // REQUISITO: Si el type del file es IMAGE, se lanzará una excepción WrongFileTypeException
    @Test
    public void testAddProperty_ImageType_ThrowsWrongFileTypeException() {
        file.setType(FileType.IMAGE);
        char[] data = "dummy".toCharArray();
        
        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty(data);
        });
    }

    // REQUISITO: newcontent se añade al content existente
    @Test
    public void testAddProperty_AddsContentCorrectly() throws Exception {
        file.setType(FileType.PROPERTY);
        String text = "Test";
        file.addProperty(text.toCharArray());
        
        assertEquals(4, file.getContent().size());
        assertEquals('T', file.getContent().get(0));
    }

    // REQUISITO: si content está vacío, getCRC32() devolverá el valor 0
    @Test
    public void testGetCRC32_EmptyContent_ReturnsZero() {
        assertEquals(0L, file.getCRC32());
    }
}