# Kata 4 · Servicio web con Javalin

API de libros que permite crear un libro y consultarlo por su identificador.
Las peticiones y las respuestas usan JSON. El catálogo se guarda en memoria
y vuelve a estar vacío al reiniciar el servidor.

## Cómo compilar y ejecutar

El proyecto usa Java 21, Maven, Javalin 7.3.0, Gson 2.13.2 y SLF4J Simple 2.0.20.

Desde la raíz del proyecto, compila con:

```powershell
mvn package
```

En IntelliJ, abre `Main.java` y pulsa Run. El servidor escucha en
`http://localhost:8084`. Déjalo en ejecución mientras usas la terminal
para enviar las peticiones.

## Clases principales

- `Libro` representa un libro con identificador y título.
- `Catalogo` valida el título, asigna un identificador y guarda el libro en memoria.
- `LibrosHttp` recibe las peticiones, llama al catálogo y usa Gson para
  leer y generar JSON.
- `Main` conecta las clases y registra las rutas en Javalin.

## Rutas y respuestas

| Método y ruta | Datos | Respuesta |
| --- | --- | --- |
| `POST /libros` | JSON con un `titulo` de texto no vacío | `201 Created` con el libro y la cabecera `Location`. |
| `GET /libros/{id}` | Identificador entero positivo | `200 OK` con el libro si existe. |
| `GET /libros/{id}` | Identificador válido de un libro inexistente | `404 Not Found` con un mensaje JSON. |
| `POST /libros` | Título vacío o cuerpo inválido | `400 Bad Request` con un mensaje JSON. |

## Verificación manual

Reinicia `Main` antes de empezar para que el catálogo esté vacío.
En PowerShell, ejecuta estos comandos uno a uno y en este orden:

```powershell
curl.exe -i http://localhost:8084/libros/1

'{"titulo":"La torre"}' | curl.exe -i -H "Content-Type: application/json" --data-binary '@-' http://localhost:8084/libros

curl.exe -i http://localhost:8084/libros/1

'{"titulo":""}' | curl.exe -i -H "Content-Type: application/json" --data-binary '@-' http://localhost:8084/libros
```

Comprobé que la primera consulta devuelve `404`, que la creación devuelve
`201` con `Location: /libros/1`, que la segunda consulta devuelve `200`
y que el título vacío devuelve `400` con «El título es obligatorio».

La creación y la consulta correcta devuelven este cuerpo:

```json
{"id":1,"titulo":"La torre"}
```

## Repeticiones

- **Día 1.** Implementé la creación y la consulta de libros y comprobé
  los estados HTTP 404, 201, 200 y 400.
- **Día 2.** Añadí «Órbitas» como libro de ejemplo al arrancar. Comprobé
    que ocupa el ID 1 y que puedo crear y consultar otro libro con el ID 2.
- **Día 3.** Limité el título a 80 caracteres. Comprobé que con 81
  caracteres el servidor devuelve 400 y que con 80 devuelve 201.
## Vídeo explicativo

[Ver la defensa de la Kata 4](https://youtu.be/vmN-1_MTgcQ)