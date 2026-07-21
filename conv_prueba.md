# Conversación con ChatGPT - Pruebas Unitarias

**Estudiante:** Samuel Esteban Dávalos Montalvo

**LLM utilizado:** GEMINI

---

## Usuario

Ya implementé la clase `File`.

Necesito escribir pruebas unitarias utilizando JUnit.

¿Qué casos debería probar?

---

## GEMINI

De acuerdo con la especificación existen cinco escenarios principales:

1. El constructor inicializa correctamente el contenido.
2. `addProperty()` agrega caracteres correctamente.
3. `addProperty(null)` lanza `InvalidContentException`.
4. Si el archivo es de tipo `IMAGE`, `addProperty()` lanza `WrongFileTypeException`.
5. `getCRC32()` devuelve `0` cuando el contenido está vacío.

---

## Usuario

¿Cómo pruebo el constructor?

---

## GEMINI

Se puede verificar que la lista exista y que inicialmente esté vacía.

```java
assertNotNull(file.getContent());
assertTrue(file.getContent().isEmpty());
```

---

## Usuario

¿Cómo pruebo que se agregan caracteres?

---

## GEMINI

Crear un archivo de tipo `PROPERTY` y ejecutar:

```java
file.addProperty("ABC".toCharArray());
```

Luego verificar:

```java
assertEquals(3, file.getContent().size());
```

---

## Usuario

¿Cómo pruebo las excepciones?

---

## GEMINI

JUnit dispone de `assertThrows()`.

Ejemplo:

```java
assertThrows(
    InvalidContentException.class,
    () -> file.addProperty(null)
);
```

y para archivos tipo IMAGE:

```java
assertThrows(
    WrongFileTypeException.class,
    () -> file.addProperty("ABC".toCharArray())
);
```

---

## Usuario

¿Cómo pruebo `getCRC32()`?

---

## GEMINI

La especificación indica que cuando el contenido está vacío debe devolver cero.

Por tanto:

```java
assertEquals(0L, file.getCRC32());
```

---

## Usuario

Ejecuté:

```text
mvn clean test
```

y obtuve:

```text
Tests run: 5
Failures: 0
Errors: 0

BUILD SUCCESS
```

---

## GEMINI

Eso confirma que:

- La implementación cumple la especificación.
- Las cinco pruebas unitarias fueron ejecutadas correctamente.
- No existen fallos ni errores de compilación.