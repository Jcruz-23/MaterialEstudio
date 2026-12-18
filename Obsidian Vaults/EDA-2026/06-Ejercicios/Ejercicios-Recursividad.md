---
title: "Ejercicios - Recursividad"
date: 2026-03-24
type: ejercicios
status: active
subject: "Estructuras de Datos y Algoritmos"
difficulty: "varias"
tags:
  - ejercicios
  - recursividad
  - pila
  - EDA
aliases:
  - "Ejercicios Recursividad"
---

# Ejercicios - Recursividad

> [!abstract] Sinopsis
> Ejercicios de práctica para dominar la recursividad, el mecanismo de pila de llamadas y técnicas de optimización como la memoización.

---

## Nivel Básico

### Ejercicio 1: Factorial Recursivo
**Objetivo**: Implementar el factorial de forma recursiva.

**Instrucciones**:
1. Implementar `factorial(int n)` recursivamente
2. Manejar el caso base (n = 0 o n = 1)
3. Incluir validación para n < 0

```java
public static long factorial(int n) {
    if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
    if (n == 0 || n == 1) return 1;
    return n * factorial(n - 1);
}
```

**Preguntas**:
- ¿Cuál es el caso base?
- ¿Qué pasa si n = 5?
- ¿Cuántas llamadas recursivas se hacen?

---

### Ejercicio 2: Potencia Recursiva
**Objetivo**: Implementar potenciación recursiva.

**Instrucciones**:
1. Implementar `potencia(base, exponente)` recursivamente
2. Optimizar usando la propiedad: `base^n = (base^(n/2))^2`

```java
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
```

**Análisis**:
- Versión ingenua: O(n)
- Versión optimizada: O(log n)

---

## Nivel Intermedio

### Ejercicio 3: Torre de Hanoi
**Objetivo**: Resolver el problema clásico de la Torre de Hanoi.

**Instrucciones**:
1. Implementar `hanoi(n, origen, destino, auxiliar)`
2. Imprimir cada movimiento
3. Contar el número total de movimientos

```java
public static void hanoi(int n, char origen, char destino, char auxiliar) {
    if (n == 1) {
        System.out.println("Mover disco 1 de " + origen + " a " + destino);
        return;
    }
    hanoi(n - 1, origen, auxiliar, destino);
    System.out.println("Mover disco " + n + " de " + origen + " a " + destino);
    hanoi(n - 1, auxiliar, destino, origen);
}
```

**Preguntas**:
- ¿Cuántos movimientos se necesitan para n discos?
- ¿Cuál es la complejidad?

---

### Ejercicio 4: Fibonacci con Memoización
**Objetivo**: Optimizar Fibonacci usando memoización.

**Instrucciones**:
1. Implementar Fibonacci recursivo ingenuo
2. Medir tiempos para n = 10, 20, 30
3. Implementar con memoización
4. Comparar tiempos

```java
// Versión ingenua - O(2^n)
public static long fibonacciIngenuo(int n) {
    if (n <= 0) return 0;
    if (n == 1) return 1;
    return fibonacciIngenuo(n - 1) + fibonacciIngenuo(n - 2);
}

// Versión con memoización - O(n)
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
```

---

## Nivel Avanzado

### Ejercicio 5: Permutaciones
**Objetivo**: Generar todas las permutaciones de un arreglo.

**Instrucciones**:
1. Implementar `permutaciones(int[] arr)`
2. Usar backtracking
3. Imprimir todas las permutaciones

```java
public static void permutaciones(int[] arr) {
    permutacionesHelper(arr, 0);
}

private static void permutacionesHelper(int[] arr, int inicio) {
    if (inicio == arr.length - 1) {
        System.out.println(java.util.Arrays.toString(arr));
        return;
    }
    
    for (int i = inicio; i < arr.length; i++) {
        intercambiar(arr, inicio, i);
        permutacionesHelper(arr, inicio + 1);
        intercambiar(arr, inicio, i); // Backtrack
    }
}
```

**Análisis**:
- ¿Cuántas permutaciones hay para n elementos?
- ¿Cuál es la complejidad?

---

### Ejercicio 6: Suma de Subconjuntos
**Objetivo**: Encontrar todos los subconjuntos que sumen un objetivo.

**Instrucciones**:
1. Implementar `sumaSubconjuntos(int[] arr, int objetivo)`
2. Usar backtracking
3. Imprimir todas las soluciones

---

## Ejercicios Teóricos

### Ejercicio 7: Análisis de Recursividad
**Instrucciones**: Analizar la complejidad de:

```java
public static int misterio(int n) {
    if (n <= 1) return n;
    return misterio(n - 1) + misterio(n - 2);
}
```

**Respuesta**: O(2^n) - Fibonacci recursivo sin memoización.

---

### Ejercicio 8: Stack Overflow
**Preguntas**:
1. ¿Cuándo ocurre StackOverflowError?
2. ¿Cómo se puede prevenir?
3. ¿Cuál es la diferencia entre recursión de cola y normal?

---

## Soluciones

> [!tip] Verificación
> Para cada ejercicio:
> 1. ¿El caso base está correctamente definido?
> 2. ¿La recursión avanza hacia el caso base?
> 3. ¿Los resultados son correctos?
> 4. ¿La complejidad es la esperada?

---

## Referencias

- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 4.
- Oracle Java Tutorials - Recursion: https://docs.oracle.com/javase/tutorial/java/javaOO/recursion.html

---
