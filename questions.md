# Preguntas — Arquitectura en Capas

## 1. ¿Qué es un controlador y de qué se encarga?
Un controlador es la capa que recibe las peticiones HTTP del cliente. Se encarga de recibir el request, llamar al servicio correspondiente y devolver la respuesta al cliente. No contiene lógica de negocio.

## 2. ¿Qué responsabilidad tiene la capa de servicio?
La capa de servicio contiene toda la lógica de negocio de la aplicación. Es la que procesa los datos, aplica reglas, transforma la información y coordina las llamadas al repositorio.

## 3. ¿Qué hace el repositorio y de qué se encarga?
El repositorio se encarga de comunicarse con la base de datos. Permite guardar, buscar, actualizar y eliminar datos. En Spring usamos JpaRepository que ya nos da métodos como save() y findAll() sin necesidad de escribir SQL.

## 4. ¿Qué es una entidad y a qué se mapea en la base de datos?
Una entidad es una clase que representa una tabla en la base de datos. Cada instancia de la entidad corresponde a una fila en esa tabla. Se marca con la anotación @Entity.

## 5. ¿Para qué sirve un DTO y por qué no devolvemos la entidad directamente?
Un DTO (Data Transfer Object) sirve para definir exactamente qué datos entran y salen de la API. No devolvemos la entidad directamente porque puede tener campos que no queremos exponer, y porque el response puede incluir campos calculados que no existen en la base de datos.

## 6. ¿Cuál es la diferencia entre un Request y un Response?
El Request es el objeto que recibe la API con los datos que envía el cliente. El Response es el objeto que devuelve la API con la información procesada. El Response puede tener más campos que el Request, como el id generado o campos calculados.

## 7. ¿Por qué separamos la aplicación en capas? Menciona una ventaja.
Separamos en capas para que cada parte tenga una sola responsabilidad. Una ventaja es que si cambia la base de datos, solo modificamos el repositorio sin tocar el controlador ni el servicio.

## 8. ¿Qué anotación se usa para marcar un controlador REST? ¿Y un servicio?
Para un controlador REST se usa @RestController. Para un servicio se usa @Service.

## 9. ¿Qué hace @RequestBody en un endpoint?
@RequestBody le indica a Spring que debe leer el cuerpo del request HTTP y convertirlo automáticamente al objeto Kotlin indicado. Por ejemplo, convierte el JSON que llega en el body a un objeto BookRequest.

## 10. ¿Cuál es el flujo que sigue un request desde que llega hasta que se guarda en la base de datos?
El cliente envía un request HTTP → el Controller lo recibe y llama al Service → el Service aplica la lógica de negocio, normaliza los datos y llama al Repository → el Repository guarda la entidad en la base de datos → el Service construye el Response → el Controller devuelve el Response al cliente.
