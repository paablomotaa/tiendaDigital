# Tienda Digital - Anotaciones

## Como instalar bd

En el proyecto, hay una carpeta bd que contiene un archivo sql para copiar y pegar
en mysql workbench.

## Anotaciones de cosas programadas.

### Excepcion personalizada

He decidido crear una excepción personalizada, que guarda el id del
producto que falla. Esto lo vi mucho en primero de DAM y me resultó bastante
útil.

### CarritoLinea

El carrito se guarda en la sesión, tal y como pedía el 
enunciado. En la sesión solo  guardo un mapa muy 
ligero en la clase Carrito.

Carrito.lineas(productoDAO) recorre el mapa, consulta cada 
producto en la base de datos y construye una LineaCarrito por cada uno. 
Si un producto ya no existe (por ejemplo, el administrador lo ha borrado),
se elimina automáticamente del carrito.

### Utils

En las utilidades, los métodos que he añadido son los siguientes:

- Web.java: Para que me escape carácteres que no escapan en HTML.
- eur: Para formatear importes en euros con formato español (con coma),
- fecha: Para formatear fechas.
- entero: Para parsear enteros sin hacerlo en el servlet directamente.
- rutaSegura: Esto es para validar la redirección del usuario y que sea
una url interna.

## Cosas que faltan

No le he añadido el hash a la contraseña por el tema de que
la base de datos antes y tal. Igual hay algunas cosas tanto de la sesión
como de la base de datos que no se si realmente gestiono bien. Me estoy
basando un poco en como programaba en Android con Kotlin que más o menos
se gestiona de la misma manera.

La Inteligencia Artificial me ha ayudado en el frontend, no tengo mucha
idea de diseño UI/UX.

## Conclusión

En resumen, he intentado adaptar este proyecto a cosas que ya sabía pero
que no solía utilizar demasiado. Han habido dificultades pero se han ido
superando con tiempo.