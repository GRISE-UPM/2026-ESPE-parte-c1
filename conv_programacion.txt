necesito que me ayudes a implementar los siguientes métodos (todo) en este código de java, acorde a las siguientes especificaciones: El content del file se implementa como un ArrayList<Character>.  Esta estructura de datos permite tanto la representación de:
•	caracteres Unicode (UTF-16) para los pares clave=valor, y 
•	Los caracteres UTF-8 necesarios para el formato PNG de 8 bits, es decir, solo se usa el byte menos significativo  (usando valores en el intervalo [0, 255]).
Implementación requerida de la clase File

La  clase File toma los siguientes valores durante la instanciación:
c	content deberá estar vacío, pero no null.

 Se deben implementar los siguientes métodos de la clase File: 

•	void addProperty(char[] newcontent)
Este método añade un par clave=valor al content de un file
c	newcontent se añade al content existente. 
c	Si newcontent es null, se lanzará una InvalidContentException.
c	Si el type del file es IMAGE, se lanzará una excepción WrongFileTypeException.


•	long getCRC32()
Este método calcula el CRC32 (código de redundancia cíclica) del content del file
c	Se devuelve el valor CRC32. Este CRC32 se proporciona como un long mediante el método calculateCRC32() de la clase FileUtils. El método calculateCRC32() no puede manejar directamente un ArrayList<Character>.  content debe transformarse en un byte[] antes de usar el método calculateCRC32().  
c	Dado que calculateCRC32() no admite arrays vacíos, si content está vacío, getCRC32()devolverá el valor 0 (cero).
Aparte, el content de FileType se compone de property, image (nada que añadir ahí) y hay un archivo FileUtils con este contenido: package es.upm.grise.profundizacion.file;

public class FileUtils {
	
	// Please notice the difference between the class diagram and this implementation
	// The reason is to facilitate unit testing
	
	long CRC32;
	
	void setCRC(long CRC32) {
		
		this.CRC32 = CRC32;
		
	}
	
	long calculateCRC32(byte[] bytes) {
		
		return this.CRC32;
		
	}

}

A continuación el File.java
package es.upm.grise.profundizacion.file;

import java.util.List;

public class File {

    private FileType type;
    private List<Character> content;

	/*
	 * Constructor
	 */
    public File() {
        
    }

	/*
	 * Method to code / test
	 */
    public void addProperty(char[] content) {

    }

	/*
	 * Method to code / test
	 */
    public long getCRC32() {
    	
        return 0L;
        
    }
    
    
	/*
	 * Setters/getters
	 */
    public void setType(FileType type) {
    	
    	this.type = type;
    	
    }
    
    public List<Character> getContent() {
    	
    	return content;
    	
    }
    
}

solo haz las funciones requeridas en la clase File 

Perfecto, vamos directo y bien hecho 💪
Solo implementaré los métodos requeridos en File.java, respetando exactamente las especificaciones que indicaste.

Consideraciones clave (aplicadas en el código)

content debe existir (no null) y empezar vacío → se inicializa en el constructor.

addProperty(char[] newcontent):

Lanza InvalidContentException si newcontent == null

Lanza WrongFileTypeException si type == FileType.IMAGE

Añade el contenido carácter por carácter al ArrayList<Character>

getCRC32():

Si content está vacío → retorna 0

Convierte ArrayList<Character> a byte[]

Usa solo el byte menos significativo ([0..255])

Llama a FileUtils.calculateCRC32(byte[])

Implementación de los métodos en File.java
public File() {
    this.content = new ArrayList<>();
}

public void addProperty(char[] newcontent) {
    if (newcontent == null) {
        throw new InvalidContentException();
    }

    if (this.type == FileType.IMAGE) {
        throw new WrongFileTypeException();
    }

    for (char c : newcontent) {
        content.add(c);
    }
}

public long getCRC32() {

    if (content.isEmpty()) {
        return 0L;
    }

    byte[] bytes = new byte[content.size()];

    for (int i = 0; i < content.size(); i++) {
        // Solo el byte menos significativo (0–255)
        bytes[i] = (byte) (content.get(i) & 0xFF);
    }

    FileUtils utils = new FileUtils();
    return utils.calculateCRC32(bytes);
}

Por qué esta implementación es correcta

✔ Respeta Unicode UTF-16 para propiedades (char)

✔ Maneja correctamente datos tipo PNG (8 bits)

✔ Cumple las excepciones exigidas

✔ Evita llamar a calculateCRC32() con arrays vacíos

✔ No modifica FileUtils (como pedía el enunciado)

Si quieres, en el siguiente mensaje puedo:

ayudarte a testearlo con JUnit

revisar si FileType está bien definido

validar esto contra el diagrama UML que te dieron
Solo dime.

me sale error en las excepciones dado que no están implementadas en ningún lado

Perfecto, ese error es normal 👍 y no es tu culpa: el enunciado asume que esas excepciones existen, pero si no están definidas, Java no compila.

Tienes dos opciones válidas, te digo cuál es la correcta en un contexto académico y te dejo el código mínimo.

✅ Opción correcta (recomendada): crear las excepciones

Si el enunciado las menciona explícitamente, deben existir aunque sean simples.

Crea dos clases nuevas en el mismo paquete
es.upm.grise.profundizacion.file

📄 InvalidContentException.java
package es.upm.grise.profundizacion.file;

public class InvalidContentException extends RuntimeException {

    public InvalidContentException() {
        super();
    }

    public InvalidContentException(String message) {
        super(message);
    }
}

📄 WrongFileTypeException.java
package es.upm.grise.profundizacion.file;

public class WrongFileTypeException extends RuntimeException {

    public WrongFileTypeException() {
        super();
    }

    public WrongFileTypeException(String message) {
        super(message);
    }
}

❓ ¿Por qué RuntimeException y no Exception?

Porque en el enunciado:

❌ NO dice que deban declararse con throws

❌ NO obliga a capturarlas

✔ Se lanzan por mal uso del método

Eso encaja perfectamente con excepciones no comprobadas (RuntimeException).

👉 Si usáramos Exception, tendrías que modificar la firma del método, lo cual rompe el enunciado.