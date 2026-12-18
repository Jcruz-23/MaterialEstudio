---
title: "Clase 12: Árboles Binarios de Búsqueda (BST) y Operaciones"
date: 2026-03-24
type: clase
status: active
clase: 12
parte: "IV - Ordenamiento y Árboles"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - arboles
  - BST
  - busqueda-binaria
  -平衡树
  - EDA
aliases:
  - "Binary Search Tree"
  - "BST"
---

# Clase 12: Árboles Binarios de Búsqueda (BST) y Operaciones

> [!abstract] Sinopsis
> Se profundiza en el Árbol Binario de Búsqueda como estructura que mantiene datos ordenados. Se implementan inserción, eliminación, búsqueda yrotaciones para balanceo básico.

---

## Objetivos de Aprendizaje

- Comprender las propiedades de un BST.
- Implementar inserción, eliminación y búsqueda en BST.
- Entender el problema del desbalance y cómo afecta el rendimiento.
- Introducir AVL como solución al desbalance.

---

## Propiedades del BST

> [!info] Propiedad fundamental
> Para cualquier nodo N en un BST:
> - Todos los valores en el subárbol izquierdo son **menores** que N
> - Todos los valores en el subárbol derecho son **mayores** que N
> - Ambos subárboles son también BSTs

---

## Diagrama de BST

```mermaid
graph TD
    A[50] --> B[30]
    A --> C[70]
    B --> D[20]
    B --> E[40]
    C --> F[60]
    C --> G[80]
    
    style A fill:#e74c3c
    style B fill:#3498db
    style C fill:#3498db
    style D fill:#2ecc71
    style E fill:#2ecc71
    style F fill:#2ecc71
    style G fill:#2ecc71
```

---

## Trace de Inserción

> [!example] Insertar {50, 30, 70, 20, 40, 60, 80} en BST

| Paso | Valor | Acción | Árbol resultante |
|------|-------|--------|------------------|
| 1 | 50 | Insertar como raíz | 50 |
| 2 | 30 | 30 < 50, ir izquierda | 50 → 30 |
| 3 | 70 | 70 > 50, ir derecha | 50 → (30, 70) |
| 4 | 20 | 20 < 50, izq; 20 < 30, izq | 50 → (30 → 20, 70) |
| 5 | 40 | 40 < 50, izq; 40 > 30, der | 50 → (30 → (20, 40), 70) |
| 6 | 60 | 60 > 50, der; 60 < 70, izq | 50 → (30 → (20, 40), 70 → 60) |
| 7 | 80 | 80 > 50, der; 80 > 70, der | 50 → (30 → (20, 40), 70 → (60, 80)) |

---

## Trace de Eliminación

> [!example] Eliminación en BST (Sznajdleder)

**Caso 1: Nodo hoja** (eliminar 20)
- 20 no tiene hijos → simplemente se elimina

**Caso 2: Un hijo** (eliminar 30 después de eliminar 20)
- 30 solo tiene hijo derecho (40) → reemplazar 30 por 40

**Caso 3: Dos hijos** (eliminar 50)
- 50 tiene hijos 30 y 70
- Encontrar sucesor inorder: mínimo del subárbol derecho = 60
- Reemplazar 50 por 60
- Eliminar 60 del subárbol derecho

```mermaid
graph TD
    A[Eliminar nodo N] --> B{¿Tiene hijos?}
    B -->|No hijos| C[Retornar null]
    B -->|Solo hijo izq| D[Retornar hijo izq]
    B -->|Solo hijo der| E[Retornar hijo der]
    B -->|Ambos hijos| F[Encontrar sucesor inorder]
    F --> G[Mínimo del subárbol derecho]
    G --> H[Reemplazar dato de N]
    H --> I[Eliminar sucesor del subárbol derecho]
```

---

## Sección nueva: Problema del BST Degenerado

> [!warning] BST degenerado (Sznajdleder)
> Si se insertan datos en orden ascendente: {1, 2, 3, 4, 5}
> El BST se convierte en una lista enlazada:
> 1 → 2 → 3 → 4 → 5
> Altura: n (en lugar de log n)
> Búsqueda: O(n) en lugar de O(log n)
> **Solución**: Usar árboles balanceados (AVL, Red-Black)

---

## Ejemplo adicional: Verificar si un Árbol es BST Válido

```java
public boolean esBST(Nodo nodo, Integer min, Integer max) {
    if (nodo == null) return true;
    if (min != null && nodo.valor <= min) return false;
    if (max != null && nodo.valor >= max) return false;
    return esBST(nodo.izq, min, nodo.valor) 
        && esBST(nodo.der, nodo.valor, max);
}
```

---

## Código de Ejemplo: BST Completo

```java
public class BST<T extends Comparable<T>> {
    
    private static class Nodo<T> {
        T dato;
        Nodo<T> izquierdo;
        Nodo<T> derecho;
        int altura; // Para AVL
        
        Nodo(T dato) {
            this.dato = dato;
            this.izquierdo = null;
            this.derecho = null;
            this.altura = 1;
        }
    }
    
    private Nodo<T> raiz;
    
    public BST() {
        this.raiz = null;
    }
    
    // ===== INSERCIÓN =====
    
    public void insertar(T dato) {
        raiz = insertarRecursivo(raiz, dato);
    }
    
    private Nodo<T> insertarRecursivo(Nodo<T> actual, T dato) {
        if (actual == null) {
            return new Nodo<>(dato);
        }
        
        int comparacion = dato.compareTo(actual.dato);
        
        if (comparacion < 0) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, dato);
        } else if (comparacion > 0) {
            actual.derecho = insertarRecursivo(actual.derecho, dato);
        }
        // Si es igual, no insercion duplicados
        
        return actual;
    }
    
    // ===== BÚSQUEDA =====
    
    public boolean contiene(T dato) {
        return contieneRecursivo(raiz, dato);
    }
    
    private boolean contieneRecursivo(Nodo<T> actual, T dato) {
        if (actual == null) return false;
        
        int comparacion = dato.compareTo(actual.dato);
        
        if (comparacion == 0) return true;
        if (comparacion < 0) return contieneRecursivo(actual.izquierdo, dato);
        return contieneRecursivo(actual.derecho, dato);
    }
    
    // ===== ELIMINACIÓN =====
    
    public void eliminar(T dato) {
        raiz = eliminarRecursivo(raiz, dato);
    }
    
    private Nodo<T> eliminarRecursivo(Nodo<T> actual, T dato) {
        if (actual == null) return null;
        
        int comparacion = dato.compareTo(actual.dato);
        
        if (comparacion < 0) {
            actual.izquierdo = eliminarRecursivo(actual.izquierdo, dato);
        } else if (comparacion > 0) {
            actual.derecho = eliminarRecursivo(actual.derecho, dato);
        } else {
            // Nodo encontrado - casos de eliminación
            
            // Caso 1: Nodo hoja
            if (actual.izquierdo == null && actual.derecho == null) {
                return null;
            }
            
            // Caso 2: Un solo hijo
            if (actual.izquierdo == null) return actual.derecho;
            if (actual.derecho == null) return actual.izquierdo;
            
            // Caso 3: Dos hijos - reemplazar con sucesor inorder
            Nodo<T> sucesor = encontrarMinimo(actual.derecho);
            actual.dato = sucesor.dato;
            actual.derecho = eliminarRecursivo(actual.derecho, sucesor.dato);
        }
        
        return actual;
    }
    
    private Nodo<T> encontrarMinimo(Nodo<T> nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo;
    }
    
    private Nodo<T> encontrarMaximo(Nodo<T> nodo) {
        while (nodo.derecho != null) {
            nodo = nodo.derecho;
        }
        return nodo;
    }
    
    // ===== OPERACIONES ADICIONALES =====
    
    public T minimo() {
        if (raiz == null) throw new IllegalStateException("BST vacío");
        return encontrarMinimo(raiz).dato;
    }
    
    public T maximo() {
        if (raiz == null) throw new IllegalStateException("BST vacío");
        return encontrarMaximo(raiz).dato;
    }
    
    public void inorden() {
        System.out.print("Inorden: ");
        inordenRecursivo(raiz);
        System.out.println();
    }
    
    private void inordenRecursivo(Nodo<T> nodo) {
        if (nodo != null) {
            inordenRecursivo(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            inordenRecursivo(nodo.derecho);
        }
    }
    
    public int altura() {
        return alturaRecursiva(raiz);
    }
    
    private int alturaRecursiva(Nodo<T> nodo) {
        if (nodo == null) return -1;
        return 1 + Math.max(
            alturaRecursiva(nodo.izquierdo),
            alturaRecursiva(nodo.derecho)
        );
    }
    
    public boolean esBST() {
        return esBSTRecursivo(raiz, null, null);
    }
    
    private boolean esBSTRecursivo(Nodo<T> nodo, T min, T max) {
        if (nodo == null) return true;
        
        if (min != null && nodo.dato.compareTo(min) <= 0) return false;
        if (max != null && nodo.dato.compareTo(max) >= 0) return false;
        
        return esBSTRecursivo(nodo.izquierdo, min, nodo.dato)
            && esBSTRecursivo(nodo.derecho, nodo.dato, max);
    }
    
    public static void main(String[] args) {
        BST<Integer> bst = new BST<>();
        
        // Insertar
        int[] datos = {50, 30, 70, 20, 40, 60, 80};
        for (int dato : datos) {
            bst.insertar(dato);
        }
        
        // Recorridos
        bst.inorden();
        
        // Búsqueda
        System.out.println("¿Contiene 40? " + bst.contiene(40));
        System.out.println("¿Contiene 99? " + bst.contiene(99));
        
        // Mínimo y máximo
        System.out.println("Mínimo: " + bst.minimo());
        System.out.println("Máximo: " + bst.maximo());
        
        // Altura
        System.out.println("Altura: " + bst.altura());
        
        // Eliminación
        bst.eliminar(30);
        System.out.print("Después de eliminar 30: ");
        bst.inorden();
        
        // Verificar BST
        System.out.println("¿Es BST válido? " + bst.esBST());
    }
}
```

---

## Casos de Eliminación

```mermaid
graph TD
    A[Eliminar nodo] --> B{¿Tiene hijos?}
    B -->|No tiene hijos| C[Retornar null]
    B -->|Un hijo| D[Retornar el hijo]
    B -->|Dos hijos| E[Encontrar sucesor inorder]
    E --> F[Reemplazar dato]
    F --> G[Eliminar sucesor del subárbol derecho]
```

---

## Complejidad

| Operación | BST Balanceado | BST Degenerado (lista) |
|-----------|----------------|------------------------|
| Inserción | O(log n) | O(n) |
| Búsqueda | O(log n) | O(n) |
| Eliminación | O(log n) | O(n) |
| Mínimo/Máximo | O(log n) | O(n) |
| Espacial | O(log n) pila | O(n) pila |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **BST degenerado**: Si se insertan datos ordenados, el BST se convierte en una lista enlazada.
> 2. **No manejar duplicados**: Definir política clara (ignorar, contar, etc.).
> 3. **Confundir sucesor con predecesor**: Sucesor inorder = mínimo del subárbol derecho.
> 4. **No actualizar altura**: En AVL, la altura es crítica para el balance.

---

## Ejercicios Propuestos

1. **Implementación completa**: Crear un BST con todas las operaciones.
2. **Validación**: Verificar si un árbol binario dado es un BST válido.
3. **Sucesor/Predecesor**: Encontrar el sucesor y predecesor de un nodo.
4. **K-esimo menor**: Encontrar el k-ésimo elemento más pequeño del BST.
5. **BST degenerado**: Comparar rendimiento BST vs AVL con datos ordenados.

---

## Referencias

- Sznajdleder, P. A. (2012). *Algoritmos a fondo*, Cap. 20.6.
- Cormen, T. H., et al. (2009). *Introduction to Algorithms*, Cap. 12.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 3.
- Goodrich, M. T., et al. (2013). *Data Structures and Algorithms in Java*, Cap. 6.

---
