---
title: "Clase 5: Recursividad y su Mecanismo de Pila"
date: 2026-03-24
type: clase
status: active
clase: 5
parte: "II - Recursividad y Complejidad"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - recursividad
  - pila
  - stack
  - LlamadaRecursiva
  - EDA
aliases:
  - "Recursividad"
  - "Recursive"
---

# Clase 5: Recursividad y su Mecanismo de Pila

> [!abstract] Sinopsis
> Se estudia la recursividad como técnica de resolución de problemas, el mecanismo de pila de llamadas (call stack), la recursividad de cola, y los casos base vs. recursivos. Se analiza elStack Overflow y su prevención.

---

## Objetivos de Aprendizaje

- Comprender el concepto de recursividad y su mecánica interna.
- Identificar casos base y recursivos.
- Analizar el consumo de memoria en la pila de llamadas.
- Implementar soluciones recursivas comunes.
- Conocer la recursividad de cola (tail recursion) y sus ventajas.

---

## Diagrama del Mecanismo de Pila

> [!quote] Analogía (Sznajdleder, Cap. 17.1)
> "Una tarea difícil puede dividirse en varias tareas más simples, cada una de las cuales puede a su vez dividirse en tareas más simples todavía hasta llegar a un nivel de simplicidad en el que ya no se justifique la necesidad de volver a dividir."

```mermaid
graph TD
    A["main() → factorial(4)"] --> B["factorial(4) → 4 * factorial(3)"]
    B --> C["factorial(3) → 3 * factorial(2)"]
    C --> D["factorial(2) → 2 * factorial(1)"]
    D --> E["factorial(1) → 1 (base)"]
    
    E --> F["factorial(2) = 2 * 1 = 2"]
    F --> G["factorial(3) = 3 * 2 = 6"]
    G --> H["factorial(4) = 4 * 6 = 24"]
    H --> I["Resultado: 24"]
```

---

## Funcionamiento de la Pila de Llamadas (Call Stack)

> [!info] Según Sznajdleder (Cap. 17.2.4)
> El **stack** o "pila de llamadas" es la sección de memoria donde las funciones almacenan los valores de sus variables locales y parámetros mientras dura su tiempo de ejecución.

### Trace de `factorial(4)` — Paso a paso

Leer la columna izquierda de arriba hacia abajo y la derecha de abajo hacia arriba:

| Llamada | Expansión | Resultado |
|---------|-----------|-----------|
| `factorial(4)` | `= 4 * factorial(4-1)` | `= 4 * 24 = 120` |
| `factorial(3)` | `= 3 * factorial(3-1)` | `= 3 * 6 = 24` |
| `factorial(2)` | `= 2 * factorial(2-1)` | `= 2 * 2 = 6` |
| `factorial(1)` | `= 1 * factorial(1-1)` | `= 1 * 1 = 2` |
| `factorial(0)` | `= 1` (caso base) | `= 1` |

### Diagrama de Pila de Llamadas

```mermaid
sequenceDiagram
    participant main
    participant f4 as factorial(4)
    participant f3 as factorial(3)
    participant f2 as factorial(2)
    participant f1 as factorial(1)
    participant f0 as factorial(0)
    
    main->>f4: factorial(4)
    Note over f4: x=4, ret=4*?
    f4->>f3: factorial(3)
    Note over f3: x=3, ret=3*?
    f3->>f2: factorial(2)
    Note over f2: x=2, ret=2*?
    f2->>f1: factorial(1)
    Note over f1: x=1, ret=1*?
    f1->>f0: factorial(0)
    Note over f0: x=0, ret=1
    f0-->>f1: return 1
    Note over f1: ret=1*1=1
    f1-->>f2: return 1
    Note over f2: ret=2*1=2
    f2-->>f3: return 2
    Note over f3: ret=3*2=6
    f3-->>f4: return 6
    Note over f4: ret=4*6=24
    f4-->>main: return 24
```

---

## Componentes de la Recursividad

> [!info] Estructura de una función recursiva
> 1. **Caso base**: Condición de terminación (evita recursión infinita).
> 2. **Caso recursivo**: Llamada a la misma función con un problema más pequeño.
> 3. **Progreso hacia la base**: Cada llamada debe acercarse al caso base.

---

## Recursividad vs. Iteratividad

> [!tip] Comparación (Sznajdleder, Cap. 17.2.5)
> - Toda función recursiva puede implementarse iterativamente.
> - La recursividad usa **más memoria** (pila de llamadas).
> - La versión iterativa generalmente es **más eficiente**.
> - La recursividad es más **elegante** para problemas naturales recursivos (árboles, divide y vencerás).

| Característica | Recursivo | Iterativo |
|----------------|-----------|-----------|
| Legibilidad | Más claro para problemas recursivos | Más verboso |
| Memoria | O(n) pila de llamadas | O(1) o O(n) explícita |
| Rendimiento | Overhead de llamadas | Generalmente más rápido |
| Caso natural | Árboles, grafos, divide y vencerás | Loops simples |

### Factorial Comparado

```java
// Recursivo (Sznajdleder, Cap. 17.2)
long factorialRecursivo(int x) {
    if (x == 0) return 1;
    return x * factorialRecursivo(x - 1);
}

// Iterativo (Sznajdleder, Cap. 17.2.5)
long factorialIterativo(int x) {
    long f = 1;
    for (int i = 2; i <= x; i++) {
        f = f * i;
    }
    return f;
}
```

---

## Código de Ejemplo: Factorial

```java
public class Recursividad {

    /**
     * Calcula el factorial de un número de forma recursiva.
     * 
     * @param n número no negativo
     * @return n! (factorial de n)
     * @throws IllegalArgumentException si n < 0
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n debe ser no negativo");
        }
        // Caso base
        if (n == 0 || n == 1) {
            return 1;
        }
        // Caso recursivo
        return n * factorial(n - 1);
    }

    /**
     * Fibonacci recursivo (ineficiente - O(2^n))
     */
    public static long fibonacciIneficiente(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return fibonacciIneficiente(n - 1) + fibonacciIneficiente(n - 2);
    }

    /**
     * Fibonacci con memoización (eficiente - O(n))
     */
    public static long fibonacciMemo(int n) {
        long[] memo = new long[n + 1];
        return fibonacciHelper(n, memo);
    }

    private static long fibonacciHelper(int n, long[] memo) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        if (memo[n] != 0) return memo[n];
        memo[n] = fibonacciHelper(n - 1, memo) + fibonacciHelper(n - 2, memo);
        return memo[n];
    }

    /**
     * Potencia recursiva - O(log n)
     */
    public static long potencia(long base, int exponente) {
        if (exponente == 0) return 1;
        if (exponente == 1) return base;
        
        long temp = potencia(base, exponente / 2);
        if (exponente % 2 == 0) {
            return temp * temp;
        } else {
            return base * temp * temp;
        }
    }

    public static void main(String[] args) {
        System.out.println("Factorial de 5: " + factorial(5));
        System.out.println("Fibonacci(10): " + fibonacciMemo(10));
        System.out.println("2^10 = " + potencia(2, 10));
    }
}
```

---

## Otros Ejemplos del Libro

### Mostrar Números Naturales (Sznajdleder, Cap. 17.3)

```java
private static void muestraNaturales(int n) {
    if (n > 0) {
        muestraNaturales(n - 1);  // llamada recursiva PRIMERO
        System.out.println(n);     // imprimir DESPUÉS
    }
}
// Salida para n=4: 0, 1, 2, 3, 4
```

> [!tip] Cambiar el orden cambia el resultado
> Si movemos `System.out.println(n)` **antes** de la llamada recursiva, los números se muestran en orden inverso: 4, 3, 2, 1, 0

### Permutaciones de Caracteres (Sznajdleder, Cap. 17.4)

```java
public static void mostrarPermutaciones(String s, StringBuffer aux) {
    if (s.length() < 3) {
        // Caso base: mostrar las 2 permutaciones triviales
        System.out.println(aux + "" + s.charAt(0) + "" + s.charAt(1));
        System.out.println(aux + "" + s.charAt(1) + "" + s.charAt(0));
    } else {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            aux.append(c);
            String s1 = removeChar(s, i);
            mostrarPermutaciones(s1, aux);
            aux.deleteCharAt(aux.length() - 1);
        }
    }
}
```

| Cadena | Permutaciones | Complejidad |
|--------|---------------|-------------|
| "AB" | AB, BA | 2 = 2! |
| "ABC" | ABC, ACB, BAC, BCA, CAB, CBA | 6 = 3! |
| "ABCD" | 24 permutaciones | 24 = 4! |
| "ABCDE" | 120 permutaciones | 120 = 5! |

> [!warning] Complejidad factorial
> Las permutaciones de n caracteres generan **n!** resultados. Para n=10 serían 3,628,800 permutaciones.

### Búsqueda Binaria Recursiva (Sznajdleder, Cap. 17.5)

```java
public static int busquedaBinaria(int[] arr, int v, int i, int j) {
    int k = (i + j) / 2;
    if (i > j) return -i;  // no encontrado
    if (arr[k] == v) return k;
    else if (arr[k] < v) return busquedaBinaria(arr, v, k + 1, j);
    else return busquedaBinaria(arr, v, i, k - 1);
}
```

### Ordenamiento por Selección Recursivo (Sznajdleder, Cap. 17.6)

```java
public static void ordenar(int[] arr, int dd) {
    if (dd < arr.length) {
        int posMin = buscarPosMinimo(arr, dd);
        int aux = arr[dd];
        arr[dd] = arr[posMin];
        arr[posMin] = aux;
        ordenar(arr, dd + 1);
    }
}
```

---

## Complejidad

| Algoritmo | Temporal | Espacial (pila) |
|-----------|----------|-----------------|
| Factorial recursivo | O(n) | O(n) |
| Fibonacci ingenuo | O(2^n) | O(n) |
| Fibonacci con memo | O(n) | O(n) |
| Potencia recursiva | O(log n) | O(log n) |
| Búsqueda binaria recursiva | O(log n) | O(log n) |
| Permutaciones | O(n × n!) | O(n) |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **Olvidar el caso base**: Causa `StackOverflowError` (recursión infinita).
> 2. **No acercarse al caso base**: Si la recursión no avanza, nunca termina.
> 3. **Stack Overflow**: Demasiadas llamadas recursivas consumen toda la memoria de la pila.
> 4. **Ineficiencia**: Fibonacci recursivo tiene complejidad exponencial — siempre usar memoización.
> 5. **Doble cálculo**: En Fibonacci sin memoización, se recalculan los mismos subproblemas muchas veces.

---

## Ejercicios Propuestos

1. **Torre de Hanoi**: Implementá la solución recursiva para n discos.
2. **Suma de dígitos**: Escribí una función recursiva que sume los dígitos de un entero.
3. **Potencia recursiva**: Implementá potenciación por cuadrado recursiva.
4. **Permutaciones**: Generá todas las permutaciones de un arreglo.
5. **Análisis**: ¿Cuál es el depth máximo de recursión para `factorial(10000)` en Java?
6. **Lista enlazada recursiva**: Recorrer una lista enlazada mostrando cada nodo (Sznajdleder, Prob. 17.3).

---

## Referencias

- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 4.
- Cormen, T. H., et al. (2009). *Introduction to Algorithms*, Cap. 4.
- Oracle Java Documentation — Recursion: https://docs.oracle.com/javase/tutorial/java/javaOO/recursion.html

---
