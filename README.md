# Parcial Final - Estructuras de Datos Aplicadas

**Nombre:** Juan Esteban Pineda
**Código:** 67032
**Fecha:** 03/06/2026

## Requisitos previos
- Java 11 o superior
- Compilador javac

## Instrucciones de ejecución

### Compilar
javac src/ejercicio_1/Ejercicio1.java
javac src/ejercicio_2/Ejercicio2.java
javac src/ejercicio_3/Ejercicio3.java
javac src/ejercicio_4/Ejercicio4.java

### Ejecutar
java src/ejercicio_1.Ejercicio1
java src/ejercicio_2.Ejercicio2
java src/ejercicio_3.Ejercicio3
java src/ejercicio_4.Ejercicio4

## Estructura del proyecto

ApellidoNombre_Codigo_ParcialFinal/
├── README.md
├── reflexion_final.md
├── src/
│   ├── ejercicio_1/Ejercicio1.java
│   ├── ejercicio_2/Ejercicio2.java
│   ├── ejercicio_3/Ejercicio3.java
│   └── ejercicio_4/Ejercicio4.java
└── evidencias/
    ├── pruebas.png
    └── capturas_opcionales/

## Descripción de los ejercicios

### Ejercicio 1
Lista enlazada para solicitudes. Elimina duplicados con HashSet, mueve prioridades altas al inicio sin sort.

### Ejercicio 2
Valida trazas con Queue (orden FIFO) y Stack (contexto LIFO).

### Ejercicio 3
Recursividad en árbol académico: cuenta actividades, profundidad, búsqueda.

### Ejercicio 4
Backtracking para asignar salas con restricciones de capacidad, horario y computador.

## Lenguaje
Java 11

## Decisiones importantes
- Ejercicio 1: Lista enlazada para O(1) en eliminaciones
- Ejercicio 2: Queue + Stack por comportamiento FIFO y LIFO
- Ejercicio 3: Recursividad por simplicidad en árboles
- Ejercicio 4: Backtracking con poda para explorar soluciones

## Casos de prueba
- Normales: ejemplos del enunciado
- Límite: listas vacías, sin prioridades altas
- Sin solución: Ejercicio 4

## Estado
Completo

