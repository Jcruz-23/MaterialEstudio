---
title: "Clase 10: Algoritmos de Ordenamiento (Simples y Avanzados)"
date: 2026-03-24
type: clase
status: active
clase: 10
parte: "IV - Ordenamiento y Árboles"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - ordenamiento
  - bubble-sort
  - selection-sort
  - insertion-sort
  - merge-sort
  - quick-sort
  - EDA
aliases:
  - "Sorting Algorithms"
  - "Algoritmos de Orden"
---

# Clase 10: Algoritmos de Ordenamiento (Simples y Avanzados)

> [!abstract] Sinopsis
> Se estudian los algoritmos de ordenamiento más importantes: desde los simples (Burbuja, Selección, Inserción) hasta los eficientes (Merge Sort, Quick Sort). Se analiza su complejidad temporal y espacial, así como su estabilidad.

---

## Objetivos de Aprendizaje

- Implementar los algoritmos de ordenamiento básicos.
- Implementar Merge Sort y Quick Sort.
- Comparar complejidades y escenarios de uso.
- Entender el concepto de estabilidad en ordenamiento.

---

## Tabla Comparativa

> [!info] Benchmark del libro (Sznajdleder, Cap. 20.2.1)
> Bubble Sort optimizado en Intel Core 2 Duo, 2.20 GHz, 2GB RAM:
> | Elementos | Tiempo |
> |-----------|--------|
> | 10 | 0 ms |
> | 100 | 0 ms |
> | 1,000 | 0 ms |
> | 10,000 | 94 ms |
> | 100,000 | 9,140 ms |
> | 1,000,000 | 951,219 ms (15.8 min) |

| Algoritmo | Mejor Caso | Peor Caso | Promedio | Espacial | Estable |
|-----------|------------|-----------|----------|----------|---------|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) | Sí |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) | No |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) | Sí |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | Sí |
| Quick Sort | O(n log n) | O(n²) | O(n log n) | O(log n) | No |

---

## Trace de Bubble Sort (Sznajdleder, Cap. 20.2)

> [!example] Bubble Sort con arr = {4, 3, 2, 1, 0}
> **Iteración 1:** {3, 2, 1, 0, 4} — El 4 "burbujea" hasta el final
> **Iteración 2:** {2, 1, 0, 3, 4} — El 3 llega a su posición
> **Iteración 3:** {1, 0, 2, 3, 4} — El 2 llega a su posición
> **Iteración 4:** {0, 1, 2, 3, 4} — El 1 llega a su posición
> **Iteración 5:** {0, 1, 2, 3, 4} — Verificación final (sin intercambios)

```mermaid
graph TD
    subgraph "Bubble Sort - Iteración 1"
        A1[4] -->|comp| A2[3]
        A2 -->|swap| B1[3]
        B1 -->|comp| B2[2]
        B2 -->|swap| C1[2]
        C1 -->|comp| C2[1]
        C2 -->|swap| D1[1]
        D1 -->|comp| D2[0]
        D2 -->|swap| E1[0]
        E1 --> E2[4]
    end
```

---

## Trace de Selection Sort (Sznajdleder, Cap. 20.3)

> [!example] Selection Sort con arr = {8, 5, 9, 3, 7, 4, 1, 6, 10, 2}
> **Paso 1:** Encontrar menor (1 en pos 6) → intercambiar con pos 0 → {**1**, 5, 9, 3, 7, 4, 8, 6, 10, 2}
> **Paso 2:** Encontrar menor (2 en pos 9) → intercambiar con pos 1 → {1, **2**, 9, 3, 7, 4, 8, 6, 10, 5}
> **Paso 3:** Encontrar menor (3 en pos 3) → intercambiar con pos 2 → {1, 2, **3**, 9, 7, 4, 8, 6, 10, 5}
> ...continuar hasta ordenar

---

## Trace de Insertion Sort (Sznajdleder, Cap. 20.4)

> [!example] Insertion Sort con arr = {5, 2, 4, 6, 1, 3}
> **Paso 1:** Insertar 2 → {**2, 5**, 4, 6, 1, 3}
> **Paso 2:** Insertar 4 → {**2, 4, 5**, 6, 1, 3}
> **Paso 3:** Insertar 6 → {**2, 4, 5, 6**, 1, 3}
> **Paso 4:** Insertar 1 → {**1, 2, 4, 5, 6**, 3}
> **Paso 5:** Insertar 3 → {**1, 2, 3, 4, 5, 6**}

---

## Código de Ejemplo: Algoritmos de Ordenamiento

```java
public class AlgoritmosOrdenamiento {
    
    /**
     * Bubble Sort - O(n²)
     * Estable: Sí
     */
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
            // Si no hubo intercambios, ya está ordenado
            if (!intercambiado) break;
        }
    }
    
    /**
     * Selection Sort - O(n²)
     * Estable: No
     */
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
    
    /**
     * Insertion Sort - O(n²)
     * Estable: Sí
     * Eficiente para datos casi ordenados
     */
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        
        for (int i = 1; i < n; i++) {
            int clave = arr[i];
            int j = i - 1;
            
            while (j >= 0 && arr[j] > clave) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = clave;
        }
    }
    
    /**
     * Merge Sort - O(n log n)
     * Estable: Sí
     * Requiere memoria adicional O(n)
     */
    public static void mergeSort(int[] arr, int izq, int der) {
        if (izq < der) {
            int medio = izq + (der - izq) / 2;
            mergeSort(arr, izq, medio);
            mergeSort(arr, medio + 1, der);
            merge(arr, izq, medio, der);
        }
    }
    
    private static void merge(int[] arr, int izq, int medio, int der) {
        int n1 = medio - izq + 1;
        int n2 = der - medio;
        
        int[] L = new int[n1];
        int[] R = new int[n2];
        
        System.arraycopy(arr, izq, L, 0, n1);
        System.arraycopy(arr, medio + 1, R, 0, n2);
        
        int i = 0, j = 0, k = izq;
        
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
    
    /**
     * Quick Sort - O(n log n) promedio
     * Estable: No
     * In-place: O(log n) espacial
     */
    public static void quickSort(int[] arr, int bajo, int alto) {
        if (bajo < alto) {
            int pivote = particion(arr, bajo, alto);
            quickSort(arr, bajo, pivote - 1);
            quickSort(arr, pivote + 1, alto);
        }
    }
    
    private static int particion(int[] arr, int bajo, int alto) {
        int pivote = arr[alto];
        int i = bajo - 1;
        
        for (int j = bajo; j < alto; j++) {
            if (arr[j] <= pivote) {
                i++;
                intercambiar(arr, i, j);
            }
        }
        intercambiar(arr, i + 1, alto);
        return i + 1;
    }
    
    private static void intercambiar(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    public static void main(String[] args) {
        int[] datos = {64, 34, 25, 12, 22, 11, 90};
        
        System.out.println("Original: " + java.util.Arrays.toString(datos));
        
        int[] copia = datos.clone();
        bubbleSort(copia);
        System.out.println("Bubble: " + java.util.Arrays.toString(copia));
        
        copia = datos.clone();
        selectionSort(copia);
        System.out.println("Selection: " + java.util.Arrays.toString(copia));
        
        copia = datos.clone();
        insertionSort(copia);
        System.out.println("Insertion: " + java.util.Arrays.toString(copia));
        
        copia = datos.clone();
        mergeSort(copia, 0, copia.length - 1);
        System.out.println("Merge: " + java.util.Arrays.toString(copia));
        
        copia = datos.clone();
        quickSort(copia, 0, copia.length - 1);
        System.out.println("Quick: " + java.util.Arrays.toString(copia));
    }
}
```

---

## Complejidad

| Algoritmo | Temporal Mejor | Temporal Peor | Temporal Promedio | Espacial |
|-----------|----------------|---------------|-------------------|----------|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) |
| Quick Sort | O(n log n) | O(n²) | O(n log n) | O(log n) |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **Out of bounds**: En Quick Sort, confundir los límites del arreglo.
> 2. **Pivote incorrecto**: Elegir siempre el último elemento como pivote causa peor caso en arreglos ordenados.
> 3. **No clonar el arreglo**: Al comparar algoritmos, trabajar sobre copias del mismo arreglo original.
> 4. **Olvidar estabilidad**: No todos los algoritmos preservan el orden de elementos iguales.
> 5. **No optimizar Bubble Sort**: Agregar flag para detectar si ya está ordenado.

---

## Ejercicios Propuestos

1. **Implementación completa**: Codificar todos los algoritmos de ordenamiento vistos.
2. **Análisis empírico**: Medir tiempos de ejecución con arreglos de diferentes tamaños.
3. **Pivote aleatorio**: Modificar Quick Sort para usar pivote aleatorio.
4. **Counting Sort**: Investigar e implementar un algoritmo de ordenamiento no comparativo.
5. **Selection Sort recursivo**: Implementar Selection Sort de forma recursiva (Sznajdleder, Cap. 17.6).

---

## Referencias

- Sznajdleder, P. A. (2012). *Algoritmos a fondo*, Cap. 17.6, 20.
- Cormen, T. H., et al. (2009). *Introduction to Algorithms*, Cap. 2-8.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 2.
- Java Arrays.sort: https://docs.oracle.com/javase/8/docs/api/java/util/Arrays.html#sort-int:A

---
