---
title: "Clase 1: Filosofía de la Materia"
date: 2026-03-24
type: clase
status: active
clase: 1
parte: "I - Fundamentos"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - fundamentos
  - filosofia
  - EDA
aliases:
  - "Filosofía EDA"
---

# Clase 1: Filosofía de la Materia

> [!abstract] Sinopsis
> Esta clase establece los cimientos conceptuales de la materia: por qué las estructuras de datos son fundamentales en ingeniería de software, cómo se relacionan con los algoritmos, y cuál es el enfoque pedagógico del curso.

---

## Objetivos de Aprendizaje

- Comprender la importancia de las estructuras de datos en el desarrollo de software eficiente.
- Entender la diferencia entre estructuras de datos y algoritmos.
- Conocer la estructura del curso y los criterios de evaluación.
- Adoptar una mentalidad de ingeniero: eficiencia, claridad y mantenibilidad.

---

## Conceptos Clave

### ¿Qué son las Estructuras de Datos?

Una **estructura de datos** es una forma organizada de almacenar y acceder a datos en memoria, de modo que se puedan realizar operaciones de manera eficiente.

> [!tip] Analogía
> Piensa en una estructura de datos como un sistema de archivos: organizar archivos en carpetas permite encontrarlos rápidamente. Un desorden total (como tener todos los archivos en la raíz) hace la búsqueda lenta e ineficiente.

### ¿Qué es un Algoritmo?

Un **algoritmo** es un conjunto finito de instrucciones paso a paso para resolver un problema específico. La calidad de un algoritmo se mide por:

- **Correctitud**: ¿Resuelve el problema?
- **Eficiencia**: ¿Cuántos recursos consume (tiempo y espacio)?
- **Legibilidad**: ¿Es comprensible y mantenible?

### La Relación entre Estructuras y Algoritmos

```
┌─────────────────────────────────────────────┐
│           ALGORITMO                         │
│  (Procedimiento para resolver un problema)  │
├─────────────────────────────────────────────┤
│           ESTRUCTURA DE DATOS               │
│  (Organización de datos en memoria)         │
├─────────────────────────────────────────────┤
│           HARDWARE                          │
│  (Memoria, CPU, Disco)                      │
└─────────────────────────────────────────────┘
```

---

## Código de Ejemplo: Hola Mundo como Punto de Partida

```java
public class FilosofiaEDA {
    public static void main(String[] args) {
        // Todo gran sistema comienza con una idea simple
        String mensaje = "Las estructuras de datos son la columna vertebral del software";
        System.out.println(mensaje);

        // La pregunta del ingeniero no es SOLO "¿funciona?",
        // sino "¿funciona BIEN?"
        int[] datos = {10, 25, 3, 47, 8};
        int suma = 0;

        for (int valor : datos) {
            suma += valor;
        }

        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + (suma / datos.length));
    }
}
```

---

## Complejidad

| Métrica | Valor |
|---------|-------|
| **Temporal** | O(1) — solo se imprimen valores |
| **Espacial** | O(n) — se almacenan n elementos en el arreglo |

---

## Errores Comunes

> [!warning] Errores frecuentes en esta etapa
> 1. **Confundir estructura de datos con tipo de dato**: `int` es un tipo de dato; `HashMap` es una estructura de datos.
> 2. **Ignorar la eficiencia**: Un `for` que recorre un arreglo es O(n), pero un buscador en un `HashMap` es O(1) en promedio.
> 3. **No pensar en escalabilidad**: Un algoritmo que funciona con 10 elementos puede fallar con 10 millones.

---

## Ejercicios Propuestos

1. **Reflexión**: Escribe en tu propio palabras la diferencia entre un tipo de dato y una estructura de datos.
2. **Análisis**: Si tenés 1,000,000 de números y necesitás encontrar el máximo, ¿cómo lo harías? ¿Y si los números ya están ordenados?
3. **Investigación**: Busca un ejemplo real donde la elección de la estructura de datos haya marcado la diferencia en el rendimiento de un sistema (ej: Google, Netflix, etc.).

---

## Referencias

- Sedgewick, R., & Wayne, K. (2011). *Algorithms* (4th ed.). Addison-Wesley.
- Cormen, T. H., et al. (2009). *Introduction to Algorithms* (3rd ed.). MIT Press.
- Goodrich, M. T., Tamassia, R., & Goldwasser, M. H. (2013). *Data Structures and Algorithms in Java* (6th ed.). Wiley.

---

> [!quote] Frase para recordar
> *"Los algoritmos son el derecho, las estructuras de datos son la izquierda. Ninguno funciona sin el otro."* — Adaptación libre

---
