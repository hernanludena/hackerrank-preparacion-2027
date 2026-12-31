# HackerRank Preparación 2027

Práctica de Java 21 con Maven, sin dependencias de ejecución.

## 01 · ROC360 · Compare Users List

[Enunciado en inglés y casos de ejemplo](docs/compare-users-list.md) · Java Intermediate · 30 minutos.

## Practicar en IntelliJ IDEA

1. Abre `pom.xml` como proyecto con JDK 21.
2. Lee [Exercise.java](src/main/java/roc360/compareusers/Exercise.java) y completa el método `compareUsers` donde aparece `TODO`. La plantilla lanza una excepción hasta que la completes.
3. Ejecuta `Exercise.main` para comprobar tu respuesta. Puedes usar `--stdin` para pegar un caso de prueba.

[User.java](src/main/java/roc360/compareusers/User.java) contiene el modelo original. [Examples.java](src/main/java/roc360/compareusers/Examples.java) ejecuta los mismos casos para tu respuesta y las tres soluciones.

<details>
<summary>Ver las tres soluciones de referencia</summary>

Ejecuta el método `main` de cada solución dentro del proyecto. Todas usan las clases compartidas.

| Versión | Cómo compara los datos |
| --- | --- |
| [Listas](src/main/java/roc360/compareusers/listas/Solution.java) | Agrupa los 17 valores en el mismo orden y compara las listas. |
| [Reflection](src/main/java/roc360/compareusers/reflection/Solution.java) | Lee los campos declarados de instancia y excluye el ID y campos sintéticos. |
| [Igualdad](src/main/java/roc360/compareusers/igualdad/Solution.java) | Define equals y hashCode sobre el ID y los 17 atributos. Usa un envoltorio ValueUser para mantener intacta la plantilla. |

El ID cero indica una inserción. Para un ID conocido, se devuelve el registro original si cambió algún atributo. Se ignoran los ID positivos desconocidos porque el enunciado no define ese caso. Con 17 atributos fijos y un HashMap, el tiempo promedio es O(n + m) y el espacio auxiliar O(n).

</details>

## Pruebas

Ejecuta `sh verificar.sh` con JDK 21 en macOS o Linux para compilar las tres variantes, comprobar el ejemplo y contrastar las salidas de consola con los dos archivos esperados. También puedes usar Maven y probar una sola versión.

~~~sh
mvn compile
java -cp target/classes roc360.compareusers.listas.Solution --stdin < samples/case0.in
~~~

Para practicar, reemplaza el cuerpo de compareUsers y vuelve a ejecutar los ejemplos. En HackerRank conserva la plantilla del editor. Los imports y el ejecutor local se reconstruyeron porque estaban ocultos en las capturas. Este material de estudio es independiente de HackerRank.
