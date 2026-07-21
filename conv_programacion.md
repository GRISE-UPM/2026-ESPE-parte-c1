# Conversación con ChatGPT - Implementación de la clase File

**Estudiante:** Samuel Esteban Dávalos Montalvo

**LLM utilizado:** GEMINI

---

## Usuario

Tengo la siguiente especificación para una clase `File`.

Debo implementar los métodos:

- `addProperty(char[] newContent)`
- `getCRC32()`

El contenido del archivo se almacena en un `ArrayList<Character>`.

Las reglas son:

- Si `newContent` es `null`, debe lanzarse `InvalidContentException`.
- Si el tipo del archivo es `IMAGE`, debe lanzarse `WrongFileTypeException`.
- El método `getCRC32()` debe convertir el contenido a un `byte[]` antes de llamar a `FileUtils.calculateCRC32()`.
- Si el contenido está vacío, debe devolver `0`.

¿Cómo debería implementar estos métodos?

---

## GEMINI

Para implementar correctamente la especificación:

### Método `addProperty()`

1. Verificar si el parámetro recibido es `null`.
2. Si es `null`, lanzar `InvalidContentException`.
3. Verificar el tipo del archivo.
4. Si el tipo es `IMAGE`, lanzar `WrongFileTypeException`.
5. Recorrer el arreglo recibido e insertar cada carácter dentro del `ArrayList<Character>`.

Un ejemplo sería:

```java
if (newContent == null) {
    throw new InvalidContentException();
}

if (type == FileType.IMAGE) {
    throw new WrongFileTypeException();
}

for(char c : newContent){
    content.add(c);
}
```

---

## Usuario

¿El constructor debe inicializar el contenido?

---

## GEMINI

Sí.

La especificación indica que el atributo `content` debe estar vacío pero nunca ser `null`.

Por ello el constructor debe inicializarlo:

```java
content = new ArrayList<>();
```

---

## Usuario

¿Cómo implemento `getCRC32()`?

---

## GEMINI

La especificación indica que `FileUtils.calculateCRC32()` recibe un `byte[]`.

Por tanto debe:

1. Verificar si `content` está vacío.
2. Si está vacío devolver `0`.
3. Crear un arreglo `byte[]`.
4. Copiar cada carácter utilizando únicamente el byte menos significativo:

```java
bytes[i] = (byte)(content.get(i) & 0xFF);
```

5. Crear un objeto `FileUtils`.
6. Invocar:

```java
return utils.calculateCRC32(bytes);
```

---

## Usuario

En el proyecto no existen las excepciones.

---

## GEMINI

En ese caso deben implementarse dos excepciones simples heredando de `RuntimeException`.

```java
public class InvalidContentException extends RuntimeException{
    public InvalidContentException(){
        super("Content cannot be null.");
    }
}
```

```java
public class WrongFileTypeException extends RuntimeException{
    public WrongFileTypeException(){
        super("Operation not allowed for IMAGE files.");
    }
}
```

---

## Resultado

Se implementaron:

- Constructor
- addProperty()
- getCRC32()
- InvalidContentException
- WrongFileTypeException

Posteriormente el proyecto compiló correctamente mediante:

```text
mvn clean test
```

obteniendo:

```text
BUILD SUCCESS
```