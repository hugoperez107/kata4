# Kata 4 - Creación de un servicio web con Javalin

## Objetivo de la entrega

Aprender a exponer operaciones Java como servicio web con Javalin y practicar con puertos y adaptadores separando la lógica del dominio, la entrada HTTP y la conversión a JSON.

## Dependencias y versión de JDK

El proyecto utiliza Apache Maven como herramienta de construcción y emplea la biblioteca estándar de Java junto con tres dependencias externas definidas en `pom.xml`:
Versión de JDK: Java 25 
Gestor de construcción: Apache Maven 
Codificación de caracteres: UTF-8
`io.javalin:javalin:7.2.4`: Framework web ligero para levantar el servidor HTTP y registrar los endpoints `/hola/{name}` y `/fibonacci`.
`com.google.code.gson:gson:2.15.0`: Serialización a formato JSON de la serie generada en `JsonSeriesSerializer`.
`org.slf4j:slf4j-simple:2.0.17`: Proveedor de logging empleado por Javalin para mostrar el estado del servidor por consola.

## Estructura de la entrega y clases principales

El código fuente sigue la estructura estándar de Maven bajo el paquete `software.ulpgc.kata4`, organizado en las ramas `main` (entrega estable) y `develop` (desarrollo incremental):

`pom.xml`: Descriptor del proyecto Maven configurado para compilar con Java 25 y codificación UTF-8.
`.gitignore`: Exclusión de archivos en git.
`src/main/java/software/ulpgc/kata4/Main.java`: Clase principal que inicia el servidor Javalin en el puerto 8081 y registra las rutas HTTP GET `/hola/{name}` y `/fibonacci`.
`src/main/java/software/ulpgc/kata4/application/UseCase.java`: Interfaz de aplicación que define el contrato `execute(String value)` para la ejecución de casos de uso.
`src/main/java/software/ulpgc/kata4/application/domain/FibonacciSeries.java`: Clase de dominio que contiene el método estático `calculate(int n)` para generar el array con los `n` primeros términos de la serie de Fibonacci.
`src/main/java/software/ulpgc/kata4/application/ports/SeriesSerializer.java`: Puerto de salida que define el contrato `serialize(int[] series)` para convertir una secuencia numérica en texto.
`src/main/java/software/ulpgc/kata4/infrastructure/adapters/ErrorResponse.java`: Record inmutable que encapsula el código de estado HTTP (int status) y el mensaje descriptivo (String error) para serializar las respuestas de error en formato JSON mediante Gson.
`src/main/java/software/ulpgc/kata4/application/usecases/FibonacciCalculationUseCase.java`: Implementación de `UseCase` que convierte el parámetro recibido a entero, invoca `FibonacciSeries.calculate` y serializa el resultado mediante `SeriesSerializer`.
`src/main/java/software/ulpgc/kata4/infrastructure/adapters/EndPoint.java`: Interfaz de infraestructura que define el contrato `execute()` para procesar peticiones web.
`src/main/java/software/ulpgc/kata4/infrastructure/adapters/JsonSeriesSerializer.java`: Adaptador de `SeriesSerializer` que serializa el array de enteros en formato JSON usando `Gson`.
`src/main/java/software/ulpgc/kata4/infrastructure/adapters/endpoints/FibonacciEndPoint.java`: Adaptador de `EndPoint` que extrae el parámetro de consulta `n` del `Context` de Javalin, delega el cálculo en `UseCase` y escribe la respuesta HTTP.
`src/main/java/software/ulpgc/kata4/infrastructure/adapters/endpoints/HolaEndPoint.java`: Adaptador de `EndPoint` que lee el parámetro de ruta `name` del `Context` de Javalin y devuelve un saludo personalizado.

## Cómo compilar y ejecutar

Mediante comandos en la terminal:

```bash
git clone https://github.com/hugoperez107/kata4.git
cd kata4
mvn clean compile exec:java -Dexec.mainClass="software.ulpgc.kata4.Main"
```

También se puede ejecutar directamente desde IntelliJ IDEA abriendo el proyecto Maven con un SDK de Java 25 configurado y lanzando la clase `Main`, para luego desde el navegador acceder al puerto 8081 y usar alguna de las rutas configuradas:
`http://localhost:8081/hola/{nombre}`
`http://localhost:8081/fibonacci?n={valor}`

## Repetición de la kata y variación introducida

La kata se desarrolló de forma incremental sobre la rama `develop` antes de integrarse en `main` en su versión original y se desarrollaron en total tres repeticiones mediante commits diferenciados en la rama `main`, conservando la estructura general, el dominio y las operaciones elegidas pero con ligeras variaciones. Cambiando los datos de ejemplo, mensajes de validación y las rutas en `Main`.

## Evidencias de verificación y pruebas realizadas

Entre otras pruebas se verificó la respuesta HTTP 200 OK al consultar el saludo personalizado en /hola/Hugo y la serie numérica en /fibonacci?n=5. Además, se comprobó el retorno de HTTP 400 Bad Request en formato JSON ante parámetros ausentes (/fibonacci), no numéricos (/fibonacci?n=abc), negativos (/fibonacci?n=-5) o en blanco, y el estado HTTP 404 Not Found en formato JSON al solicitar una ruta inexistente (/fibonacc).

`http://localhost:8081/hola/Hugo`
```json
{
  "message": "Hola Hugo!!!"
}
```

`http://localhost:8081/fibonacci`
```json
{
  "status": 400,
  "error": "Falta el parámetro 'n' en la petición. Indica cuántos términos deseas calcular."
}
```

## Vídeo explicativo

