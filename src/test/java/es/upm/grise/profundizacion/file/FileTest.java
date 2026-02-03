package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class FileTest {
    
    // Creamos un simulacro (mock) de FileUtils para no depender de su implementación real
    @Mock
    private FileUtils fileUtils;

    // Inyectamos ese mock dentro de nuestra instancia de File
    @InjectMocks
    private File file;

    @BeforeEach
    public void setUp() {
        // Mockito se encarga de la inicialización gracias a @ExtendWith
        // Por defecto, file.type es null y content está vacío (por el constructor de File)
    }

    // 1. Prueba: addProperty lanza InvalidContentException si newcontent es null
    @Test
    public void testAddProperty_NullContent_ThrowsInvalidContentException() {
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(null);
        });
    }

    // 2. Prueba: addProperty lanza WrongFileTypeException si el tipo es IMAGE
    @Test
    public void testAddProperty_ImageFileType_ThrowsWrongFileTypeException() {
        file.setType(FileType.IMAGE);
        char[] content = {'a', 'b'};
        
        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty(content);
        });
    }

    // 3. Prueba: addProperty añade correctamente el contenido si todo está bien
    @Test
    public void testAddProperty_ValidContent_AddsToContentList() throws Exception {
        file.setType(FileType.PROPERTY);
        char[] newContent = {'H', 'e', 'l', 'l', 'o'};
        
        file.addProperty(newContent);
        
        List<Character> savedContent = file.getContent();
        assertEquals(5, savedContent.size(), "El tamaño del contenido debería ser 5");
        assertEquals('H', savedContent.get(0), "El primer carácter debería ser 'H'");
    }

    // 4. Prueba: getCRC32 devuelve 0 si el contenido está vacío
    @Test
    public void testGetCRC32_EmptyContent_ReturnsZero() {
        // El contenido está vacío por defecto al instanciar File
        long crc = file.getCRC32();
        assertEquals(0L, crc, "El CRC32 debería ser 0 para contenido vacío");
    }

    // 5. Prueba: getCRC32 llama a FileUtils y devuelve su resultado
    @Test
    public void testGetCRC32_NonEmptyContent_CallsFileUtils() throws Exception {
        // Configuramos el escenario
        file.setType(FileType.PROPERTY);
        file.addProperty(new char[]{'A'});
        
        // Entrenamos al mock: cuando le pidan calcular CRC32, devuelve 12345L
        when(fileUtils.calculateCRC32(any(byte[].class))).thenReturn(12345L);
        
        long result = file.getCRC32();
        
        // Verificamos que el resultado es el que devolvió el mock
        assertEquals(12345L, result);
        
        // Verificamos que se llamó al método del mock una vez
        verify(fileUtils, times(1)).calculateCRC32(any(byte[].class));
    }

    // 6. Prueba: getCRC32 convierte correctamente char a byte (byte menos significativo)
    @Test
    public void testGetCRC32_ContentConversion_UsesLeastSignificantByte() throws Exception {
        file.setType(FileType.PROPERTY);
        // Usamos un carácter que tenga datos en los bits superiores para probar la máscara 0xFF
        // \u1234 -> hex 1234. El byte menos significativo es 34 (hex) = 52 (decimal)
        char complexChar = '\u1234'; 
        file.addProperty(new char[]{complexChar});
        
        // Ejecutamos el método
        file.getCRC32();
        
        // Capturamos el argumento que se le pasó a FileUtils
        org.mockito.ArgumentCaptor<byte[]> captor = org.mockito.ArgumentCaptor.forClass(byte[].class);
        verify(fileUtils).calculateCRC32(captor.capture());
        
        byte[] passedBytes = captor.getValue();
        assertEquals(1, passedBytes.length);
        // Verificamos que se tomó solo el byte menos significativo (0x34)
        assertEquals((byte)0x34, passedBytes[0], "Debería haber tomado solo el byte menos significativo");
    }
}