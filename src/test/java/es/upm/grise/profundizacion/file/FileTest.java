package es.upm.grise.profundizacion.file;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.zip.CRC32;

import static org.junit.jupiter.api.Assertions.*;

public class FileTest {

    private File propertyFile;
    private File imageFile;

    @BeforeEach
    void setUp() {
        // Inicializamos instancias frescas antes de cada test
        propertyFile = new File(FileType.PROPERTY, "/sistema/config.prop");
        imageFile = new File(FileType.IMAGE, "/imagenes/logo.png");
    }

    @Test
    @DisplayName("Debe agregar contenido correctamente a un archivo PROPERTY")
    void testAddPropertyToPropertyFile() throws Exception {
        char[] data = {'D', 'A', 'T', 'E', '=', '2', '0', '2', '5'};
        
        propertyFile.addProperty(data);

        // Verificamos indirectamente a través del tamaño del disco
        assertEquals(9, propertyFile.getDiskSize(), "El tamaño del archivo debería ser igual a la cantidad de caracteres agregados.");
    }

    @Test
    @DisplayName("Debe acumular contenido cuando se llama addProperty múltiples veces")
    void testAddPropertyAccumulation() throws Exception {
        char[] part1 = {'A', '='};
        char[] part2 = {'1'};

        propertyFile.addProperty(part1);
        propertyFile.addProperty(part2);

        assertEquals(3, propertyFile.getDiskSize());
    }

    @Test
    @DisplayName("Debe lanzar WrongFileTypeException al agregar propiedad a un archivo IMAGE")
    void testAddPropertyToImageFileThrowsException() {
        char[] data = {'T', 'E', 'S', 'T'};

        Exception exception = assertThrows(WrongFileTypeException.class, () -> {
            imageFile.addProperty(data);
        });

        assertEquals("No se pueden agregar propiedades a un archivo de tipo IMAGE.", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar InvalidContentException cuando el contenido es null")
    void testAddPropertyWithNullContentThrowsException() {
        Exception exception = assertThrows(InvalidContentException.class, () -> {
            propertyFile.addProperty(null);
        });

        assertEquals("El contenido no puede ser nulo.", exception.getMessage());
    }

    @Test
    @DisplayName("getCRC32 debe devolver 0 si el archivo está vacío")
    void testGetCRC32EmptyContent() {
        long crc = propertyFile.getCRC32();
        assertEquals(0, crc, "El CRC32 de un archivo vacío debe ser 0.");
    }

    @Test
    @DisplayName("getCRC32 debe calcular el valor correcto para contenido ASCII")
    void testGetCRC32Calculation() throws Exception {
        // '1', '2', '3' en bytes son 49, 50, 51
        char[] data = {'1', '2', '3'};
        propertyFile.addProperty(data);

        // Calculamos el esperado usando la clase estándar de Java para verificar nuestra implementación
        CRC32 expectedCrc = new CRC32();
        expectedCrc.update(new byte[]{49, 50, 51});

        assertEquals(expectedCrc.getValue(), propertyFile.getCRC32());
    }

    @Test
    @DisplayName("getCRC32 debe usar solo el byte menos significativo (LSB) de los caracteres")
    void testGetCRC32WithHighByteCharacters() throws Exception {
        // Usamos un caracter Unicode que tenga bits en el byte alto (ej. '\uFF41' -> LSB es 0x41 que es 'A')
        // '\uFF41' & 0xFF == 0x41 ('A')
        char highByteChar = '\uFF41'; 
        char[] data = {highByteChar};
        
        propertyFile.addProperty(data);

        CRC32 expectedCrc = new CRC32();
        expectedCrc.update(new byte[]{(byte) 'A'}); // Esperamos que se comporte como 'A'

        assertEquals(expectedCrc.getValue(), propertyFile.getCRC32(), "El cálculo debe ignorar el byte más significativo.");
    }
}