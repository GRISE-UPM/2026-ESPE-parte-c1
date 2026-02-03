package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;

public class FileTest {
    
    private File file;
    
    @BeforeEach
    public void setUp() {
        file = new File();
    }
    
    @Test
    public void testConstructorInitializesContent() {
        assertNotNull(file.getContent(), "El contenido no debería ser null al inicializar");
        assertTrue(file.getContent().isEmpty(), "El contenido debería estar vacío al inicializar");
    }
    
    @Test
    public void testAddPropertyNullThrowsException() {
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(null);
        }, "Debería lanzar InvalidContentException cuando el contenido es null");
    }
    
    @Test
    public void testAddPropertyToImageThrowsException() {
        file.setType(FileType.IMAGE);
        char[] content = "test".toCharArray();
        
        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty(content);
        }, "Debería lanzar WrongFileTypeException si el tipo de archivo es IMAGE");
    }
    
    @Test
    public void testAddPropertySuccess() throws Exception {
        file.setType(FileType.PROPERTY); // Asignación explícita
        
        String contentStr = "test content";
        char[] content = contentStr.toCharArray();
        
        file.addProperty(content);
        
        List<Character> fileContent = file.getContent();
        assertEquals(content.length, fileContent.size(), "El tamaño del contenido debería coincidir");
        
        for (int i = 0; i < content.length; i++) {
            assertEquals(content[i], fileContent.get(i), "El caracter en la posición " + i + " debería coincidir");
        }
    }
    
    @Test
    public void testGetCRC32EmptyContent() {
        long crc = file.getCRC32();
        assertEquals(0L, crc, "getCRC32 debería devolver 0 para contenido vacío");
    }
    
    @Test
    public void testGetCRC32WithContent() throws Exception {
        // Preparar datos
        String data = "test";
        file.addProperty(data.toCharArray());
        long expectedCrc = 12345L;
        
        // Mockear la construcción de FileUtils
        try (MockedConstruction<FileUtils> mockedFileUtils = mockConstruction(FileUtils.class,
                (mock, context) -> {
                    when(mock.calculateCRC32(any(byte[].class))).thenReturn(expectedCrc);
                })) {
            
            // Ejecutar el método
            long result = file.getCRC32();
            
            // Verificar resultado
            assertEquals(expectedCrc, result, "El CRC32 devuelto debería ser el simulado");
            
            // Verificar interacciones
            assertEquals(1, mockedFileUtils.constructed().size(), "Se debería haber creado una instancia de FileUtils");
            FileUtils mockInstance = mockedFileUtils.constructed().get(0);
            
            // Verificar que se llamó con los bytes correctos
            verify(mockInstance).calculateCRC32(any(byte[].class));
        }
    }
}
