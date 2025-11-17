## Java version 8
* 💡 Conceptos clave: Lambdas, Streams, Optional, Date & Time API. 
---

## Java version 11
* 💡 Conceptos clave: var, nuevos métodos de String, HttpClient.
---

## Java version 17
* 💡 Conceptos clave: Records, Pattern Matching, Switch Expressions, Sealed Classes.

---

## Java version 21
* 💡 Conceptos clave: Virtual Threads, Record Patterns, Pattern Matching para switch.

---

## Streams

* filter()** → quedarte solo con palabras > 4 chars
* **map()** → pasar todo a mayúsculas
* **flatMap()** → separar frases en palabras
* **sorted()** → ordenar alumnos por edad
* **distinct()** → palabras sin repetir
* **limit()** / **skip()** → primeros 3 y últimos 3
* **collect(toList())** → guardar resultados
* **collect(toSet())** → ver qué cambia
* **collect(toMap())** → mapear nombre → promedio
* **collect(groupingBy())** → agrupar alumnos por “aprobado vs no”
* **collect(joining())** → unir palabras en una sola string
* **reduce()** → sumar edades o concatenar strings
* **anyMatch()** → ¿hay alguien con promedio > 9?
* **allMatch()** → ¿todos mayores de edad?
* **noneMatch()** → ¿ninguno mayor de 30?
* **findFirst()** → primer alumno
* **findAny()** → cualquier palabra

---

## Optional

* **ofNullable()** → envolver valores que pueden ser null
* **isPresent()** / isEmpty() → validar
* **ifPresent()** → imprimir valores válidos
* **map()** → transformar nombre a mayúsculas
* **flatMap()** → transformar a Optional vacío si está en blanco
* **orElse()** → devolver un nombre por defecto
* **orElseGet()** → generar un valor nuevo
* **orElseThrow()** → lanzar excepción si no hay nombre

---

## Date & Time API
Con LocalDate:
* LocalDate.parse("2000-01-10")
* Period.between(fechaNacimiento, LocalDate.now()) → calcular edad
* Duration.between() → medir tiempo de ejecución
*now() → timestamps
* DateTimeFormatter → formatear fechas
---

## Records
* Un objeto inmutable es aquel cuyos atributos no pueden ser modificados una vez que se ha creado el objeto. En el caso de los records, 
estos son inmutables, es decir, una vez que se ha creado un objeto de tipo record, no se pueden modificar sus atributos. 
* Lo que distingue de clases "normales" es que no tiene setters.
* Se recomienda usar record para clases DTOs

---
