---
title: "Ejercicios - Ordenamiento"
date: 2026-03-24
type: ejercicios
status: active
subject: "Estructuras de Datos y Algoritmos"
difficulty: "varias"
tags:
  - ejercicios
  - ordenamiento
  - bubble-sort
  - merge-sort
  - quick-sort
  - EDA
aliases:
  - "Ejercicios Ordenamiento"
---

# Ejercicios - Ordenamiento

> [!abstract] Sinopsis
> Ejercicios de práctica para implementar y analizar algoritmos de ordenamiento.

---

## Nivel Básico

### Ejercicio 1: Implementación de Bubble Sort
**Objetivo**: Implementar y analizar el algoritmo de ordenamiento por burbuja.

**Instrucciones**:
1. Implementar `bubbleSort(int[] arr)` con optimización (flag de intercambio)
2. Probar con: `{64, 34, 25, 12, 22, 11, 90}`
3. Contar el número de intercambios

```java
public static void bubbleSort(int[] arr) {
    int n = arr.length;
    boolean intercambiado;
    
    for (int i = 0; i < n - 1; i++) {
        intercambiado = false;
        for (int j = 0; j < n - i - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                intercambiar(arr, j, j + 1);
                intercambiado = true;
            }
        }
        if (!intercambiado) break; // Ya ordenado
    }
}
```

**Preguntas**:
- ¿Cuántos intercambios se realizan en el mejor caso?
- ¿Cuántos en el peor caso?
- ¿Por qué la optimización con flag mejora el mejor caso?

---

### Ejercicio 2: Selection Sort
**Objetivo**: Implementar ordenamiento por selección.

**Instrucciones**:
1. Implementar `selectionSort(int[] arr)`
2. Probar con diferentes arreglos
3. Comparar número de intercambios con Bubble Sort

```java
public static void selectionSort(int[] arr) {
    int n = arr.length;
    
    for (int i = 0; i < n - 1; i++) {
        int indiceMinimo = i;
        for (int j = i + 1; j < n; j++) {
            if (arr[j] < arr[indiceMinimo]) {
                indiceMinimo = j;
            }
        }
        if (indiceMinimo != i) {
            intercambiar(arr, i, indiceMinimo);
        }
    }
}
```

---

## Nivel Intermedio

### Ejercicio 3: Merge Sort
**Objetivo**: Implementar ordenamiento por mezcla.

**Instrucciones**:
1. Implementar `mergeSort(int[] arr, int izq, int der)`
2. Implementar la función `merge`
3. Probar con diferentes tamaños

```java
public static void mergeSort(int[] arr, int izq, int der) {
    if (izq < der) {
        int medio = izq + (der - izq) / 2;
        mergeSort(arr, izq, medio);
        mergeSort(arr, medio + 1, der);
        merge(arr, izq, medio, der);
    }
}
```

**Análisis**:
- ¿Por qué es estable?
- ¿Cuál es el costo espacial?
- ¿Cómo se compara con Quick Sort?

---

### Ejercicio 4: Quick Sort
**Objetivo**: Implementar ordenamiento rápido.

**Instrucciones**:
1. Implementar `quickSort(int[] arr, int bajo, int alto)`
2. Implementar la función `particion`
3. Probar con diferentes arreglos

```java
public static void quickSort(int[] arr, int bajo, int alto) {
    if (bajo < alto) {
        int pivote = particion(arr, bajo, alto);
        quickSort(arr, bajo, pivote - 1);
        quickSort(arr, pivote + 1, alto);
    }
}
```

**Preguntas**:
- ¿Por qué puede ser O(n²) en el peor caso?
- ¿Cómo se puede mejorar usando pivote aleatorio?

---

## Nivel Avanzado

### Ejercicio 5: Comparación Empírica
**Objetivo**: Comparar el rendimiento de diferentes algoritmos.

**Instrucciones**:
1. Implementar todos los algoritmos vistos
2. Medir tiempos para n = 100, 1000, 10000
3. Crear un gráfico comparativo
4. Analizar resultados

```java
public static void compararAlgoritmos() {
    int[] tamanios = {100, 1000, 10000};
    
    for (int n : tamanios) {
        int[] original = generarArregloAleatorio(n);
        
        System.out.println("n = " + n);
        
        // Bubble Sort
        int[] copia = original.clone();
        long inicio = System.nanoTime();
        bubbleSort(copia);
        long fin = System.nanoTime();
        System.out.println("Bubble: " + (fin - inicio) / 1000000.0 + " ms");
        
        // Selection Sort
        copia = original.clone();
        inicio = System.nanoTime();
        selectionSort(copia);
        fin = System.nanoTime();
        System.out.println("Selection: " + (fin - inicio) / 1000000.0 + " ms");
        
        // Merge Sort
        copia = original.clone();
        inicio = System.nanoTime();
        mergeSort(copia, 0, copia.length - 1);
        fin = System.nanoTime();
        System.out.println("Merge: " + (fin - inicio) / 1000000.0 + " ms");
        
        // Quick Sort
        copia = original.clone();
        inicio = System.nanoTime();
        quickSort(copia, 0, copia.length - 1);
        fin = System.nanoTime();
        System.out.println("Quick: " + (fin - inicio) / 1000000.0 + " ms");
        
        System.out.println();
    }
}
```

---

### Ejercicio 6: Estabilidad
**Preguntas**:
1. ¿Qué significa que un algoritmo sea estable?
2. ¿Qué algoritmos son estables?
3. ¿Por qué la estabilidad importa?

**Respuesta esperada**:
- Un algoritmo es estable si preserva el orden relativo de elementos iguales.
- Estables: Bubble Sort, Insertion Sort, Merge Sort.
- No estables: Selection Sort, Quick Sort.

---

## Ejercicios Teóricos

### Ejercicio 7: Complejidad
**Instrucciones**: Completar la tabla:

| Algoritmo | Mejor | Promedio | Peor | Espacial | Estable |
|-----------|-------|----------|------|----------|---------|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) | Sí |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) | No |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) | Sí |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | Sí |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) | No |

---

### Ejercicio 8: Cuándo Usar Cada Algoritmo
**Preguntas**:
1. ¿Cuándo usar Bubble Sort?
2. ¿Cuándo usar Quick Sort?
3. ¿Cuándo usar Merge Sort?
4. ¿Cuándo usar Insertion Sort?

---

## Soluciones

> [!tip] Verificación
> Para cada ejercicio:
> 1. ¿El algoritmo está correctamente implementado?
> 2. ¿Los resultados son correctos?
> 3. ¿La complejidad es la esperada?
> 4. ¿Los gráficos son interpretados correctamente?

---

## Referencias

- Cormen, T. H., et al. (2009). *Introduction to Algorithms*, Cap. 2-8.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 2.

---
