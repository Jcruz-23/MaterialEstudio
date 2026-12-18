---
title: "Heap (Montículo)"
date: 2026-03-24
type: tema-adicional
status: active
subject: "Estructuras de Datos y Algoritmos"
tags:
  - tema-adicional
  - heap
  - monticulo
  - prioridad
  - cola-prioridad
  - EDA
aliases:
  - "Binary Heap"
  - "Priority Queue"
---

# Heap (Montículo)

> [!abstract] Sinopsis
> El Heap es una estructura de árbol binario completado que satisface la propiedad de heap (mínimo o máximo). Se utiliza para implementar colas de prioridad y algoritmos de ordenamiento (Heap Sort).

---

## Objetivos de Aprendizaje

- Comprender la propiedad de heap y sus variantes.
- Implementar un heap binario usando un arreglo.
- Implementar Heap Sort.
- Aplicar heaps en colas de prioridad.

---

## Propiedad de Heap

> [!info] Definición
> - **Heap Mínimo**: Para cada nodo N, el valor de N es ≤ el valor de sus hijos.
> - **Heap Máximo**: Para cada nodo N, el valor de N es ≥ el valor de sus hijos.

---

## Diagrama de Heap Máximo

```mermaid
graph TD
    A[90] --> B[80]
    A --> C[70]
    B --> D[60]
    B --> E[50]
    C --> F[40]
    C --> G[30]
    
    style A fill:#e74c3c
    style B fill:#3498db
    style C fill:#3498db
    style D fill:#2ecc71
    style E fill:#2ecc71
    style F fill:#2ecc71
    style G fill:#2ecc71
```

---

## Representación en Arreglo

Para un nodo en posición `i`:
- **Hijo izquierdo**: `2*i + 1`
- **Hijo derecho**: `2*i + 2`
- **Padre**: `(i - 1) / 2`

---

## Código de Ejemplo: Heap Máximo

```java
public class HeapMaximo {
    
    private int[] elementos;
    private int tamanio;
    private int capacidad;
    
    public HeapMaximo(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = new int[capacidad];
        this.tamanio = 0;
    }
    
    /**
     * Inserta un elemento en el heap.
     * Temporal: O(log n)
     */
    public void insertar(int valor) {
        if (tamanio == capacidad) {
            throw new IllegalStateException("Heap lleno");
        }
        
        elementos[tamanio] = valor;
        tamanio++;
        heapifyArriba(tamanio - 1);
    }
    
    /**
     * Extrae y retorna el elemento máximo (raíz).
     * Temporal: O(log n)
     */
    public int extraerMaximo() {
        if (tamanio == 0) {
            throw new IllegalStateException("Heap vacío");
        }
        
        int maximo = elementos[0];
        elementos[0] = elementos[tamanio - 1];
        tamanio--;
        heapifyAbajo(0);
        
        return maximo;
    }
    
    /**
     * Retorna el elemento máximo sin removerlo.
     * Temporal: O(1)
     */
    public int verMaximo() {
        if (tamanio == 0) {
            throw new IllegalStateException("Heap vacío");
        }
        return elementos[0];
    }
    
    /**
     * Restaura la propiedad de heap hacia arriba.
     */
    private void heapifyArriba(int indice) {
        while (indice > 0) {
            int padre = (indice - 1) / 2;
            
            if (elementos[indice] > elementos[padre]) {
                intercambiar(indice, padre);
                indice = padre;
            } else {
                break;
            }
        }
    }
    
    /**
     * Restaura la propiedad de heap hacia abajo.
     */
    private void heapifyAbajo(int indice) {
        while (true) {
            int hijoIzq = 2 * indice + 1;
            int hijoDer = 2 * indice + 2;
            int mayor = indice;
            
            if (hijoIzq < tamanio && elementos[hijoIzq] > elementos[mayor]) {
                mayor = hijoIzq;
            }
            if (hijoDer < tamanio && elementos[hijoDer] > elementos[mayor]) {
                mayor = hijoDer;
            }
            
            if (mayor != indice) {
                intercambiar(indice, mayor);
                indice = mayor;
            } else {
                break;
            }
        }
    }
    
    private void intercambiar(int i, int j) {
        int temp = elementos[i];
        elementos[i] = elementos[j];
        elementos[j] = temp;
    }
    
    public boolean isEmpty() {
        return tamanio == 0;
    }
    
    public int size() {
        return tamanio;
    }
    
    /**
     * Heap Sort - O(n log n)
     */
    public static void heapSort(int[] arr) {
        int n = arr.length;
        
        // Construir heap máximo
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyAbajo(arr, n, i);
        }
        
        // Extraer elementos del heap
        for (int i = n - 1; i > 0; i--) {
            intercambiar(arr, 0, i);
            heapifyAbajo(arr, i, 0);
        }
    }
    
    private static void heapifyAbajo(int[] arr, int n, int indice) {
        int mayor = indice;
        int hijoIzq = 2 * indice + 1;
        int hijoDer = 2 * indice + 2;
        
        if (hijoIzq < n && arr[hijoIzq] > arr[mayor]) {
            mayor = hijoIzq;
        }
        if (hijoDer < n && arr[hijoDer] > arr[mayor]) {
            mayor = hijoDer;
        }
        
        if (mayor != indice) {
            intercambiar(arr, indice, mayor);
            heapifyAbajo(arr, n, mayor);
        }
    }
    
    private static void intercambiar(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    public static void main(String[] args) {
        HeapMaximo heap = new HeapMaximo(10);
        
        heap.insertar(30);
        heap.insertar(50);
        heap.insertar(10);
        heap.insertar(70);
        heap.insertar(20);
        
        System.out.println("Máximo: " + heap.verMaximo());
        
        System.out.print("Extracciones: ");
        while (!heap.isEmpty()) {
            System.out.print(heap.extraerMaximo() + " ");
        }
        System.out.println();
        
        // Heap Sort
        int[] datos = {12, 11, 13, 5, 6, 7};
        System.out.println("\nOriginal: " + java.util.Arrays.toString(datos));
        heapSort(datos);
        System.out.println("Ordenado: " + java.util.Arrays.toString(datos));
    }
}
```

---

## Complejidad

| Operación | Temporal | Espacial |
|-----------|----------|----------|
| `insertar` | O(log n) | O(1) |
| `extraerMaximo` | O(log n) | O(1) |
| `verMaximo` | O(1) | O(1) |
| `construirHeap` | O(n) | O(1) |
| `Heap Sort` | O(n log n) | O(1) |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **Confundir índices**: Hijos en `2*i+1` y `2*i+2`, padre en `(i-1)/2`.
> 2. **No heapify completo**: Al construir, empezar desde el último nodo interno.
> 3. **Heap desbalanceado**: Un heap debe ser un árbol binario completado.
> 4. **No actualizar tamanio**: Olvidar incrementar/decrementar el contador.

---

## Diagrama de Heap Máximo

```mermaid
graph TD
    A[90] --> B[80]
    A --> C[70]
    B --> D[60]
    B --> E[50]
    C --> F[40]
    C --> G[30]
    
    style A fill:#e74c3c
    style B fill:#3498db
    style C fill:#3498db
    style D fill:#2ecc71
    style E fill:#2ecc71
    style F fill:#2ecc71
    style G fill:#2ecc71
```

---

## Representación en Arreglo

> [!info] Fórmulas de índices
> Para un nodo en posición `i`:
> - **Hijo izquierdo**: `2*i + 1`
> - **Hijo derecho**: `2*i + 2`
> - **Padre**: `(i - 1) / 2`

```mermaid
graph LR
    subgraph "Árbol"
        A[90] --> B[80]
        A --> C[70]
        B --> D[60]
        B --> E[50]
        C --> F[40]
        C --> G[30]
    end
    
    subgraph "Arreglo"
        arr["[90, 80, 70, 60, 50, 40, 30]"]
    end
```

---

## Trace de Inserción con heapifyArriba

> [!example] Insertar {30, 50, 10, 70, 20}

| Paso | Valor | Arreglo | Acción |
|------|-------|---------|--------|
| 1 | 30 | [30] | Insertar en posición 0 |
| 2 | 50 | [30, 50] | heapifyArriba: 50 > 30, intercambiar |
| 2 | 50 | [50, 30] | Heap restaurado |
| 3 | 10 | [50, 30, 10] | heapifyArriba: 10 < 30, OK |
| 4 | 70 | [50, 30, 10, 70] | heapifyArriba: 70 > 30, intercambiar |
| 4 | 70 | [50, 70, 10, 30] | heapifyArriba: 70 > 50, intercambiar |
| 4 | 70 | [70, 50, 10, 30] | Heap restaurado |
| 5 | 20 | [70, 50, 10, 30, 20] | heapifyArriba: 20 < 50, OK |

---

## Trace de Heap Sort

> [!example] Heap Sort con arr = {12, 11, 13, 5, 6, 7}
> **Paso 1: Construir heap máximo**
> Arrangement: [13, 11, 12, 5, 6, 7]
> 
> **Paso 2: Extraer elementos**
> - Intercambiar 13 ↔ 7 → heapify [7, 11, 12, 5, 6] → [12, 11, 7, 5, 6]
> - Intercambiar 12 ↔ 6 → heapify [6, 11, 7, 5] → [11, 6, 7, 5]
> - Intercambiar 11 ↔ 5 → heapify [5, 6, 7] → [7, 6, 5]
> - Intercambiar 7 ↔ 5 → heapify [5, 6] → [6, 5]
> - Intercambiar 6 ↔ 5 → [5, 6]
> Resultado: [5, 6, 7, 11, 12, 13]

---

## Sección nueva: Construir Heap en O(n)

> [!info] Optimización
> En lugar de insertar uno por uno (O(n log n)), se puede construir el heap
> en O(n) empezando desde el último nodo interno y aplicando heapifyAbajo.

```java
// Construir heap en O(n)
for (int i = n / 2 - 1; i >= 0; i--) {
    heapifyAbajo(arr, n, i);
}
```

---

## Ejercicios Propuestos

1. **Implementación**: Crear un HeapMínimo con las mismas operaciones.
2. **K-esimo mayor**: Encontrar el k-ésimo elemento mayor usando un heap.
3. **Fusión de k sorted lists**: Usar un heap para fusionar k listas ordenadas.
4. **Top K**: Encontrar los K elementos más frecuentes en un arreglo.

---

## Referencias

- Sznajdleder, P. A. (2012). *Algoritmos a fondo*, Cap. 6, 20.6.
- Cormen, T. H., et al. (2009). *Introduction to Algorithms*, Cap. 6.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 2.
- Java PriorityQueue: https://docs.oracle.com/javase/8/docs/api/java/util/PriorityQueue.html

---
