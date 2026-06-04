# Parcial Final - Estructuras de Datos Aplicadas

**Nombre:** [Juan Esteban Pineda]  
**Código:** [67032]  
**Fecha:** [03/06/2026]

---

## Requisitos previos

- Java 11 o superior
- Compilador javac

---

## Instrucciones de ejecución

### Compilar todos los ejercicios

```bash
javac src/ejercicio_1/Ejercicio1.java
javac src/ejercicio_2/Ejercicio2.java
javac src/ejercicio_3/Ejercicio3.java
javac src/ejercicio_4/Ejercicio4.java
Ejecutar cada ejercicio
Ejercicio 1:

bash
java src/ejercicio_1.Ejercicio1
Ejercicio 2:

bash
java src/ejercicio_2.Ejercicio2
Ejercicio 3:

bash
java src/ejercicio_3.Ejercicio3
Ejercicio 4:

bash
java src/ejercicio_4.Ejercicio4
Estructura del proyecto
text
ApellidoNombre_Codigo_ParcialFinal/
├── README.md
├── src/
│   ├── ejercicio_1/
│   │   └── Ejercicio1.java
│   ├── ejercicio_2/
│   │   └── Ejercicio2.java
│   ├── ejercicio_3/
│   │   └── Ejercicio3.java
│   └── ejercicio_4/
│       └── Ejercicio4.java
├── evidencias/
│   ├── pruebas.png
│   └── capturas_opcionales/
└── reflexion_final.md
Descripción de los ejercicios
Ejercicio 1 - Auditoría de solicitudes
Gestiona solicitudes académicas usando una lista simplemente enlazada. Realiza:

Inserción al final

Eliminación de duplicados por ID (con HashSet)

Movimiento de prioridad alta al inicio (sin sort)

Eliminación de solicitudes canceladas

Complejidad: O(n) para todas las operaciones.

Ejercicio 2 - Validador de trazas
Valida secuencias de acciones (ABRIR_PREGUNTA, RESPONDER, VOLVER, ENVIAR) usando:

Cola (Queue): Procesa acciones en orden FIFO

Pila (Stack): Mantiene el contexto de navegación

Complejidad: O(n) temporal, O(n) espacial.

Ejercicio 3 - Estructura jerárquica
Recorre recursivamente un árbol académico para:

Contar actividades

Calcular profundidad máxima

Buscar actividades por nombre

Imprimir con indentación

Complejidad: O(n) temporal.

Ejercicio 4 - Asignación de salas
Asigna evaluaciones a salas usando backtracking. Restricciones:

Capacidad suficiente

Franja horaria disponible

Requisito de computador

No dos evaluaciones en misma sala/franja

Complejidad: O(S^E) en peor caso, con poda.

Lenguaje y versiones
Herramienta	Versión
Lenguaje	Java
Versión	11 o superior
Compilador	javac
Decisiones importantes
Ejercicio 1: Lista enlazada para eliminaciones O(1), HashSet para duplicados.

Ejercicio 2: Queue para orden FIFO, Stack para contexto LIFO.

Ejercicio 3: Recursividad con casos base claros.

Ejercicio 4: Backtracking con poda y ordenamiento de evaluaciones.

Casos de prueba incluidos
Casos normales (ejemplos del enunciado)

Casos límite (listas vacías, sin prioridades altas)

Casos sin solución (Ejercicio 4)

