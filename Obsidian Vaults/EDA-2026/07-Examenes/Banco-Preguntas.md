---
title: "Banco de Preguntas - Exámenes"
date: 2026-03-24
type: examen
status: active
subject: "Estructuras de Datos y Algoritmos"
tags:
  - examen
  - preguntas
  - evaluacion
  - EDA
aliases:
  - "Preguntas Examen"
  - "Banco Preguntas EDA"
---

# Banco de Preguntas — Exámenes

> [!abstract] Sinopsis
> Recopilación de preguntas de exámenes anteriores y ejercicios de práctica para evaluaciones. Organizadas por tema y dificultad.

---

## Estructura del Banco

Cada sección contiene preguntas de diferentes tipos:
- **Teóricas**: Conceptos, definiciones, comparaciones
- **Prácticas**: Implementación de código
- **Análisis**: Complejidad, eficiencia, toma de decisiones

---

## Parte I: Fundamentos y Entorno de Desarrollo

### Preguntas Teóricas

1. **Definición**: Explica la diferencia entre una estructura de datos y un tipo de dato. Da ejemplos de cada uno.

2. **Entorno Java**: Describe el rol de la JVM, JRE y JDK en el ecosistema Java. ¿Por qué es importante la portabilidad de "write once, run anywhere"?

3. **Git**: Explica el flujo de trabajo de GitFlow. ¿Cuándo se usa una rama `feature`, `develop` y `main`?

4. **IA en Desarrollo**: ¿Cómo pueden los agentes de IA asistir en el desarrollo de software? Menciona ventajas y limitaciones.

### Preguntas Prácticas

5. **Código**: Escribe un programa en Java que recorra un arreglo de enteros y calcule la suma de sus elementos. Analiza su complejidad.

6. **Git**: Simula un conflicto de fusión (merge) y explica cómo resolverlo.

---

## Parte II: Pensamiento Recursivo y Análisis Asintótico

### Preguntas Teóricas

7. **Recursividad**: Explica el mecanismo de pila (stack) que utiliza la recursividad. ¿Qué es un stack overflow?

8. **Big O**: Compara O(1), O(log n), O(n), O(n log n), O(n²) y O(2ⁿ). Ordena de menor a mayor crecimiento.

9. **Teorema Maestro**: ¿Cuándo se aplica el teorema maestro? Ejemplifica con un caso.

### Preguntas Prácticas

10. **Recursión**: Implementa la función factorial de forma recursiva y analiza su complejidad temporal y espacial.

11. **Recursión**: Implementa la secuencia de Fibonacci de forma recursiva. ¿Por qué es ineficiente? Propone una mejora.

---

## Parte III: Estructuras de Datos Lineales y ADTs

### Preguntas Teóricas

12. **Pila vs Cola**: Compara las estructuras Pila y Cola. ¿Cuáles son sus casos de uso típicos?

13. **Listas Enlazadas**: Explica las diferencias entre una lista enlazada simple y una doblemente enlazada. ¿Cuándo usar cada una?

14. **Cola Circular**: ¿Por qué una cola circular es más eficiente que una cola lineal con arreglos? Analiza la complejidad de las operaciones.

### Preguntas Prácticas

15. **Pila**: Implementa una pila usando un arreglo dinámico en Java. Incluye operaciones push, pop, peek y isEmpty.

16. **Cola**: Implementa una cola circular con arreglos. Explica cómo se detecta si la cola está llena o vacía.

17. **Lista Enlazada**: Implementa una lista enlazada simple con operaciones de inserción, eliminación y búsqueda.

---

## Parte IV: Estructuras Jerárquicas y Ordenamiento

### Preguntas Teóricas

18. **Ordenamiento**: Compara Merge Sort y Quick Sort. ¿En qué casos es preferible uno sobre otro?

19. **Árboles**: Define las propiedades de un árbol binario de búsqueda (BST). ¿Qué lo diferencia de un árbol binario general?

20. **Recorridos**: Explica las diferencias entre los recorridos DFS (inorden, preorden, postorden) y BFS (por niveles).

### Preguntas Prácticas

21. **Merge Sort**: Implementa Merge Sort de forma recursiva. Analiza su complejidad temporal y espacial.

22. **Quick Sort**: Implementa Quick Sort con pivote aleatorio. ¿Cómo mejora esto el peor caso?

23. **BST**: Implementa un BST con operaciones de inserción, búsqueda, eliminación y recorrido inorden.

---

## Temas Adicionales

### Preguntas Teóricas

24. **Tablas Hash**: Explica cómo funciona una tabla hash. ¿Qué es una colisión y cómo se resuelve?

25. **Grafos**: Define las representaciones de un grafo: matriz de adyacencia y lista de adyacencia. ¿Cuándo usar cada una?

26. **Heap**: Explica las propiedades de un heap (máximo y mínimo). ¿Cómo se implementa un heapify?

### Preguntas Prácticas

27. **Hash**: Implementa una tabla hash con encadenamiento (chaining) para resolver colisiones.

28. **Grafo**: Implementa un grafo usando listas de adyacencia. Implementa BFS y DFS.

---

## Nivel de Dificultad

| Dificultad | Descripción | Ejemplos |
|------------|-------------|----------|
| **Básico** | Definiciones, conceptos fundamentales | Preguntas 1-6 |
| **Intermedio** | Implementaciones, análisis de complejidad | Preguntas 7-17 |
| **Avanzado** | Optimización, diseños complejos, comparaciones | Preguntas 18-28 |

---

## Referencias

- Cormen, T. H., et al. (2009). *Introduction to Algorithms* (3rd ed.). MIT Press.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms* (4th ed.). Addison-Wesley.
- Goodrich, M. T., Tamassia, R., & Goldwasser, M. H. (2013). *Data Structures and Algorithms in Java* (6th ed.). Wiley.

---

> [!tip] Consejo para el examen
> Practicá implementar cada estructura de datos desde cero. No solo memorices la teoría: entendé el porqué de cada decisión de diseño.

---