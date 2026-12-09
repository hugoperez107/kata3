# Kata 3 - Consumo de un servicio web y serialización JSON

## Objetivo de la entrega

Aprender a consumir un servicio web con HttpClient de Java y practicar la transformación de la respuesta en objetos Java y la serialización de un resultado propio con Gson.

## Dependencias y versión de JDK

El proyecto utiliza Apache Maven como herramienta de construcción y emplea la biblioteca estándar de Java junto con Gson para el procesamiento de JSON:
Versión de JDK: Java 25 
Gestor de construcción: Apache Maven 
Codificación de caracteres: UTF-8
Dependencias externas: `com.google.code.gson:gson:2.15.0` (deserialización de respuestas JSON de RandomUser y serialización del resumen de salida)

## Estructura de la entrega y clases principales

El código fuente sigue la estructura estándar de Maven bajo el paquete `software.ulpgc.kata3`, organizado en las ramas `main` (entrega estable) y `develop` (desarrollo incremental):

`pom.xml`: Descriptor del proyecto Maven configurado para compilar con Java 25 y codificación UTF-8.
`.gitignore`: Exclusión de archivos en git.
`src/main/java/software/ulpgc/kata3/Main.java`: Clase principal que instancia `RandomUserStore`, carga la lista de usuarios, construye `UserResponseDto` y serializa el resultado en formato JSON legible mediante `GsonBuilder`.
`src/main/java/software/ulpgc/kata3/UserDto.java`: DTO externo que mapea directamente la respuesta JSON anidada de la API de RandomUser.
`src/main/java/software/ulpgc/kata3/domain/model/User.java`: record inmutable del dominio que representa un usuario mediante su nombre completo (`String name`) y su fecha de nacimiento (`Instant birthday`).
`src/main/java/software/ulpgc/kata3/ports/UserStore.java`: Puerto de entrada que define el contrato `load()` para obtener la colección de usuarios.
`src/main/java/software/ulpgc/kata3/ports/UserDisplay.java`: Puerto de salida que define el contrato `show(User)` para representar un usuario.
`src/main/java/software/ulpgc/kata3/adapters/RandomUserStore.java`: Adaptador de `UserStore` que realiza peticiones HTTP GET a `https://randomuser.me/api` mediante `HttpClient`, deserializa los objetos con Gson y los transforma en registros `User`.
`src/main/java/software/ulpgc/kata3/adapters/ConsoleUserDisplay.java`: Adaptador de `UserDisplay` que imprime cada usuario por consola.
`src/main/java/software/ulpgc/kata3/adapters/UserResponseDto.java`: DTO de salida que encapsula los metadatos de la consulta `Metadata` y transforma cada `User` en `UserOutputDto` con la fecha en formato ISO-8601.

## Cómo compilar y ejecutar

Mediante comandos en la terminal:

```bash
git clone https://github.com/hugoperez107/kata3.git
cd kata3
mvn clean compile exec:java -Dexec.mainClass="software.ulpgc.kata3.Main"
```

También se puede ejecutar directamente desde IntelliJ IDEA abriendo el proyecto Maven con un SDK de Java 25 configurado y lanzando la clase `Main`.

## Repetición de la kata y variación introducida

La kata se desarrolló de forma incremental sobre la rama `develop` antes de integrarse en `main` en su versión original y se desarrollaron en total tres repeticiones mediante commits diferenciados en la rama `main`, manteniendo la estructura general pero con ligeras variaciones en los campos seleccionados, usando otros campos como la edad y el email del usuario, y filtrando por género y nacionalidad.

## Evidencias de verificación y pruebas realizadas

Entre otras evidencias se verificó la petición HTTP GET a `https://randomuser.me/api`, la deserialización de la respuesta JSON mediante `UserDto` hacia el modelo de dominio `User` y la serialización final a JSON a través de `UserResponseDto`. Ejecutando `Main` configurado para solicitar 3 usuarios, la salida obtenida en consola fue:

```json
{
  "metadata": {
    "totalCount": 3,
    "generatedAt": "2026-12-02T09:54:41.874520Z"
  },
  "users": [
    {
      "name": "Don Hunter",
      "birthday": "1976-06-22T05:52:42Z"
    },
    {
      "name": "Thomas Hagen",
      "birthday": "1995-07-02T14:35:39.047Z"
    },
    {
      "name": "Lauren Thomas",
      "birthday": "1969-10-04T00:59:17.368Z"
    }
  ]
}
```

## Vídeo explicativo

