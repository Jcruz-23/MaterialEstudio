---
title: "Clase 6: Análisis de Algoritmos e Introducción a Big O"
date: 2026-03-24
type: clase
status: active
clase: 6
parte: "II - Recursividad y Complejidad"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - complejidad
  - big-o
  - analisis-algoritmos
  - notacion-asintotica
  - EDA
aliases:
  - "Big O"
  - "Complejidad Algorítmica"
---

# Clase 6: Análisis de Algoritmos e Introducción a Big O

> [!abstract] Sinopsis
> Se presenta la notación asintótica (Big O, Omega, Theta) para medir la eficiencia de algoritmos. Se analizan patrones comunes de complejidad y se comparan algoritmos en función de su comportamiento a escala.

---
Objetivos de Aprendizaje

- Comprender la notación Big O, Omega y Theta.
- Analizar la complejidad temporal y espacial de algoritmos simples.
- Comparar algoritmos usando la jerarquía de complejidad.
- Aplicar reglas de simplificación de Big O.
## Objetivos de Aprendizaje

- Comprender la notación Big O, Omega y Theta.
- Analizar la complejidad temporal y espacial de algoritmos simples.
- Comparar algoritmos usando la jerarquía de complejidad.
- Aplicar reglas de simplificación de Big O.

---

## Metodología de Análisis Paso a Paso

> [!example] Proceso de análisis (Sznajdleder, Cap. 19.2)
> 1. Identificar las instrucciones fijas (se ejecutan siempre)
> 2. Identificar las instrucciones que dependen de n
> 3. Contar unidades de tiempo por instrucción
> 4. Construir la función f(n)
> 5. Simplificar eliminando constantes y términos menores

### Ejemplo: Búsqueda Secuencial (Sznajdleder, Cap. 19.2.1)

```java
int busquedaSecuencial(int[] arr, int len, int v) {
    int i = 0;                          // 1 unidad
    while (i < len && arr[i] != v) {    // 4 unidades por iteración
        i = i + 1;       p               // 2 unidades por iteración
    }
    return i < len ? i : -1;            // 2 unidades
}
```

| Instrucción | Unidades de tiempo |
|-------------|-------------------|
| `i = 0` | 1 |
| `i < len && arr[i] != v` (fija) | 4 |
| `return` | 2 |
| **Subtotal fijo** | **7** |
| `i = i + 1` (por iteración) | 2n |
| `i < len && arr[i] != v` (por iteración) | 4n |
| **Total** | **f(n) = 6n + 7** |

> [!tip] Simplificación
> Eliminamos constantes y términos menores: **f(n) = 6n + 7 → O(n)**

---

## Derivación Matemática de Búsqueda Binaria

> [!math] Derivación de O(log n) (Sznajdleder, Cap. 19.3.1)
> En la n-ésima iteración se procesan `len/2^n` elementos.
> Peor caso cuando `len/2^n = 1`:
> ```
> 2^n = len
> n = log₂(len)
> ```
> Por lo tanto: **O(log n)**

### Comparación Visual: Secuencial vs. Binaria

```mermaid
graph LR
    subgraph "Búsqueda Secuencial O(n)"
        A1[3] --> A2[4]
        A2 --> A3[6]
        A3 --> A4[8]
        A4 --> A5[9]
        A5 --> A6[12]
        A6 --> A7[14]
        A7 -->|encontrado| A8[✓]
    end
    
    subgraph "Búsqueda Binaria O(log n)"
        B1[3...47] -->|mitad| B2[3...14]
        B2 -->|mitad| B3[3...8]
        B3 -->|mitad| B4[6...8]
        B4 -->|encontrado| B5[✓]
    end
```

---

## Omega (Ω) y Theta (Θ)

> [!info] Notaciones adicionales (Sznajdleder, Cap. 19.4)
> - **Ω(g(x))**: Cota inferior asintótica — mejor caso del algoritmo
> - **Θ(g(x))**: Cota ajustada asintótica — cuando mejor y peor caso son del mismo orden

| Notación | Significado | Ejemplo |
|----------|-------------|---------|
| O(g(n)) | Cota superior (peor caso) | Búsqueda lineal: O(n) |
| Ω(g(n)) | Cota inferior (mejor caso) | Búsqueda lineal: Ω(1) |
| Θ(g(n)) | Cota ajustada | Merge Sort: Θ(n log n) |

---

## Tabla Comparativa de Complejidades

| n | O(1) | O(log n) | O(n) | O(n log n) | O(n²) |
|---|------|----------|------|------------|-------|
| 10 | 1 | 3 | 10 | 33 | 100 |
| 100 | 1 | 7 | 100 | 664 | 10,000 |
| 1,000 | 1 | 10 | 1,000 | 9,966 | 1,000,000 |
| 10,000 | 1 | 13 | 10,000 | 132,877 | 100,000,000 |
| 100,000 | 1 | 17 | 100,000 | 1,660,964 | 10,000,000,000 |

> [!warning] Impacto práctico
> Con n = 1,000,000:
> - O(1): 1 operación
> - O(log n): 20 operaciones
> - O(n): 1,000,000 operaciones
> - O(n²): 1,000,000,000,000 operaciones (¡imposible!)

---

## Jerarquía de Complejidad

```mermaid
graph LR
    A["O(1)"] --> B["O(log n)"]
    B --> C["O(n)"]
    C --> D["O(n log n)"]
    D --> E["O(n²)"]
    E --> F["O(n³)"]
    F --> G["O(2ⁿ)"]
    G --> H["O(n!)"]
    
    style A fill:#2ecc71
    style B fill:#2ecc71
    style C fill:#f39c12
    style D fill:#f39c12
    style E fill:#e74c3c
    style F fill:#e74c3c
    style G fill:#c0392b
    style H fill:#c0392b
```

| Complejidad | Nombre      | Ejemplo                  | n=10⁶ operaciones |
| ----------- | ----------- | ------------------------ | ----------------- |
| O(1)        | Constante   | Acceso a arreglo         | 1                 |
| O(log n)    | Logarítmica | Búsqueda binaria         | 20                |
| O(n)        | Lineal      | Búsqueda lineal          | 10⁶               |
| O(n log n)  | Lineal-log  | Merge Sort               | 2×10⁷             |
| O(n²)       | Cuadrática  | Bubble Sort              | 10¹²              |
| O(n³)       | Cúbica      | Multiplicación matricial | 10¹⁸              |
| O(2ⁿ)       | Exponencial | Subconjuntos             | Infinito          |
| O(n!)       | Factorial   | Permutaciones            | Infinito          |

---

## Reglas de Simplificación

> [!tip] Reglas para calcular Big O
> 1. **Eliminá constantes**: O(2n) → O(n)
> 2. **Eliminá términos menores**: O(n² + n) → O(n²)
> 3. **Distintos factores**: O(m + n) → O(m + n) (no se puede simplificar)
> 4. **Factores multiplicativos**: O(m × n) → O(m × n)

---

## Código de Ejemplo: Análisis de Complejidad

```java
public class AnalisisComplejidad {

    // O(1) - Constante
    public static int accesoDirecto(int[] arr, int indice) {
        return arr[indice];
    }

    // O(n) - Lineal
    public static int busquedaLineal(int[] arr, int objetivo) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == objetivo) {
                return i;
            }
        }
        return -1;
    }

    // O(log n) - Logarítmica
    public static int busquedaBinaria(int[] arr, int objetivo) {
        int izq = 0;
        int der = arr.length - 1;
        
        while (izq <= der) {
            int medio = izq + (der - izq) / 2;
            if (arr[medio] == objetivo) {
                return medio;
            } else if (arr[medio] < objetivo) {
                izq = medio + 1;
            } else {
                der = medio - 1;
            }
        }
        return -1;
    }

    // O(n²) - Cuadrática
    public static void ordenamientoBurbuja(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // O(n log n) - Merge Sort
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

    public static void main(String[] args) {
        int[] datos = {64, 34, 25, 12, 22, 11, 90};
        
        System.out.println("Búsqueda lineal: " + busquedaLineal(datos, 22));
        
        java.util.Arrays.sort(datos);
        System.out.println("Búsqueda binaria: " + busquedaBinaria(datos, 22));
        
        System.out.println("Ordenando con Merge Sort...");
        mergeSort(datos, 0, datos.length - 1);
    }
}
```

---

## Complejidad

| Algoritmo | Temporal Mejor | Temporal Peor | Espacial |
|-----------|----------------|---------------|----------|
| Acceso directo | O(1) | O(1) | O(1) |
| Búsqueda lineal | O(1) | O(n) | O(1) |
| Búsqueda binaria | O(1) | O(log n) | O(1) |
| Bubble Sort | O(n) | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n log n) | O(n) |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **Confundir O(n) con O(2n)**: Las constantes se eliminan en Big O.
> 2. **Ignorar el caso peor**: Siempre analizar el peor escenario para garantizar rendimiento.
> 3. **Olvidar el espacio**: Big O incluye complejidad espacial (memoria adicional).
> 4. **No analizar el conjunto completo**: Un `for` dentro de otro `for` = O(n²), no O(n).

---

## Ejercicios Propuestos

1. **Análisis manual**: Determiná la complejidad de cada función sin ejecutar el código.
2. **Comparación**: Con n = 1000, ¿cuántas operaciones realiza cada complejidad?
3. **Implementación**: Implementá búsqueda binaria recursiva y analizá su complejidad.
4. **Gráficos**: Creá un gráfico mostrando el crecimiento de O(1), O(log n), O(n), O(n²).

---

## Referencias

- Sznajdleder, P. A. (2012). *Algoritmos a fondo*, Cap. 19.
- Cormen, T. H., et al. (2009). *Introduction to Algorithms*, Cap. 2.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 1.
- Big-O Cheat Sheet: https://www.bigocheatsheet.com/

---
