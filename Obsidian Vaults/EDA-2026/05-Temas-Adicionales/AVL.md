---
title: "Árboles AVL"
date: 2026-03-24
type: tema-adicional
status: active
subject: "Estructuras de Datos y Algoritmos"
tags:
  - tema-adicional
  - arboles
  - AVL
  - balanceo
  - rotacion
  - EDA
aliases:
  - "AVL Tree"
  - "Árbol Balanceado"
---

# Árboles AVL

> [!abstract] Sinopsis
> El Árbol AVL es un BST auto-balanceado donde la diferencia de altura entre los subárboles izquierdo y derecho de cualquier nodo no puede ser mayor a 1. Se estudian rotaciones simples y dobles para mantener el balance.

---

## Objetivos de Aprendizaje

- Comprender la propiedad de balance AVL.
- Implementar rotaciones simples (izquierda, derecha).
- Implementar rotaciones dobles (izquierda-derecha, derecha-izquierda).
- Implementar inserción y eliminación con balanceo automático.

---

## Propiedad AVL

> [!info] Factor de Balance
> Para cada nodo N:
> - **Balance(N) = altura(izquierdo) - altura(derecho)**
> - **|Balance(N)| ≤ 1** para que el árbol esté balanceado

---

## Diagrama de Rotaciones

```mermaid
graph TD
    subgraph "Rotación Derecha"
        A1[A] --> B1[B]
        B1 --> C1[C]
    end
    
    subgraph "Rotación Izquierda"
        A2[A] --> C2[C]
        C2 --> B2[B]
    end
    
    subgraph "Rotación Derecha-Izquierda"
        A3[A] --> C3[C]
        C3 --> B3[B]
    end
    
    subgraph "Rotación Izquierda-Derecha"
        A4[A] --> B4[B]
        B4 --> C4[C]
    end
```

---

## Código de Ejemplo: Árbol AVL

```java
public class AVLTree<T extends Comparable<T>> {
    
    private static class Nodo<T> {
        T dato;
        Nodo<T> izquierdo;
        Nodo<T> derecho;
        int altura;
        
        Nodo(T dato) {
            this.dato = dato;
            this.altura = 1;
        }
    }
    
    private Nodo<T> raiz;
    
    // ===== UTILIDADES =====
    
    private int altura(Nodo<T> nodo) {
        return nodo == null ? 0 : nodo.altura;
    }
    
    private int balance(Nodo<T> nodo) {
        return nodo == null ? 0 : altura(nodo.izquierdo) - altura(nodo.derecho);
    }
    
    private void actualizarAltura(Nodo<T> nodo) {
        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
    }
    
    // ===== ROTACIONES =====
    
    /**
     * Rotación simple a la derecha
     */
    private Nodo<T> rotarDerecha(Nodo<T> y) {
        Nodo<T> x = y.izquierdo;
        Nodo<T> T2 = x.derecho;
        
        x.derecho = y;
        y.izquierdo = T2;
        
        actualizarAltura(y);
        actualizarAltura(x);
        
        return x;
    }
    
    /**
     * Rotación simple a la izquierda
     */
    private Nodo<T> rotarIzquierda(Nodo<T> x) {
        Nodo<T> y = x.derecho;
        Nodo<T> T2 = y.izquierdo;
        
        y.izquierdo = x;
        x.derecho = T2;
        
        actualizarAltura(x);
        actualizarAltura(y);
        
        return y;
    }
    
    // ===== INSERCIÓN =====
    
    public void insertar(T dato) {
        raiz = insertarRecursivo(raiz, dato);
    }
    
    private Nodo<T> insertarRecursivo(Nodo<T> nodo, T dato) {
        if (nodo == null) {
            return new Nodo<>(dato);
        }
        
        int comparacion = dato.compareTo(nodo.dato);
        
        if (comparacion < 0) {
            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato);
        } else if (comparacion > 0) {
            nodo.derecho = insertarRecursivo(nodo.derecho, dato);
        } else {
            return nodo; // Duplicados no permitidos
        }
        
        actualizarAltura(nodo);
        return balancear(nodo);
    }
    
    // ===== ELIMINACIÓN =====
    
    public void eliminar(T dato) {
        raiz = eliminarRecursivo(raiz, dato);
    }
    
    private Nodo<T> eliminarRecursivo(Nodo<T> nodo, T dato) {
        if (nodo == null) return null;
        
        int comparacion = dato.compareTo(nodo.dato);
        
        if (comparacion < 0) {
            nodo.izquierdo = eliminarRecursivo(nodo.izquierdo, dato);
        } else if (comparacion > 0) {
            nodo.derecho = eliminarRecursivo(nodo.derecho, dato);
        } else {
            // Nodo encontrado
            if (nodo.izquierdo == null && nodo.derecho == null) {
                return null;
            }
            if (nodo.izquierdo == null) return nodo.derecho;
            if (nodo.derecho == null) return nodo.izquierdo;
            
            // Dos hijos: sucesor inorder
            Nodo<T> sucesor = encontrarMinimo(nodo.derecho);
            nodo.dato = sucesor.dato;
            nodo.derecho = eliminarRecursivo(nodo.derecho, sucesor.dato);
        }
        
        actualizarAltura(nodo);
        return balancear(nodo);
    }
    
    private Nodo<T> encontrarMinimo(Nodo<T> nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo;
    }
    
    // ===== BALANCEO =====
    
    private Nodo<T> balancear(Nodo<T> nodo) {
        int balanceFactor = balance(nodo);
        
        // Caso Izquierda-Izquierda
        if (balanceFactor > 1 && balance(nodo.izquierdo) >= 0) {
            return rotarDerecha(nodo);
        }
        
        // Caso Derecha-Derecha
        if (balanceFactor < -1 && balance(nodo.derecho) <= 0) {
            return rotarIzquierda(nodo);
        }
        
        // Caso Izquierda-Derecha
        if (balanceFactor > 1 && balance(nodo.izquierdo) < 0) {
            nodo.izquierdo = rotarIzquierda(nodo.izquierdo);
            return rotarDerecha(nodo);
        }
        
        // Caso Derecha-Izquierda
        if (balanceFactor < -1 && balance(nodo.derecho) > 0) {
            nodo.derecho = rotarDerecha(nodo.derecho);
            return rotarIzquierda(nodo);
        }
        
        return nodo;
    }
    
    // ===== RECORRIDOS =====
    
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
    
    public static void main(String[] args) {
        AVLTree<Integer> avl = new AVLTree<>();
        
        // Insertar en orden ascendente (causaría degeneración en BST normal)
        for (int i = 1; i <= 7; i++) {
            avl.insertar(i);
        }
        
        avl.inorden();
        System.out.println("Altura: " + avl.altura(avl.raiz));
    }
}
```

---

## Casos de Balanceo

```mermaid
graph TD
    A[Desbalance detectado] --> B{¿Dónde está el desbalance?}
    B -->|Izquierda-Izquierda| C[Rotación Derecha]
    B -->|Derecha-Derecha| D[Rotación Izquierda]
    B -->|Izquierda-Derecha| E[Rotación Izquierda + Derecha]
    B -->|Derecha-Izquierda| F[Rotación Derecha + Izquierda]
```

---

## Complejidad

| Operación | BST Normal | AVL Tree |
|-----------|------------|----------|
| Inserción | O(n) peor caso | O(log n) garantizado |
| Búsqueda | O(n) peor caso | O(log n) garantizado |
| Eliminación | O(n) peor caso | O(log n) garantizado |
| Espacial | O(n) | O(n) |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **No actualizar altura**: Después de cada rotación, recalculá la altura.
> 2. **Confundir casos**: Izquierda-Izquierda ≠ Izquierda-Derecha.
> 3. **No balancear después de eliminar**: La eliminación también puede desbalancear.
> 4. **Rotaciones incorrectas**: Verificar que las referencias se actualizan correctamente.

---

## Diagrama de Rotaciones

```mermaid
graph TD
    subgraph "Rotación Derecha (caso I-I)"
        A1[30] --> B1[20]
        B1 --> C1[10]
    end
    A1 -.->|rotar| B2[20]
    B2 --> A2[10]
    B2 --> C2[30]
    
    subgraph "Rotación Izquierda (caso D-D)"
        A3[10] --> C3[20]
        C3 --> B3[30]
    end
    A3 -.->|rotar| B4[20]
    B4 --> A4[10]
    B4 --> C4[30]
    
    subgraph "Rotación Izquierda-Derecha"
        A5[30] --> B5[10]
        B5 --> C5[20]
    end
    
    subgraph "Rotación Derecha-Izquierda"
        A6[10] --> C6[30]
        C6 --> B6[20]
    end
```

---

## Trace de Inserción con Balanceo

> [!example] Insertar {1, 2, 3, 4, 5, 6, 7} en AVL

| Insertar | Árbol | Balance | Acción |
|----------|-------|---------|--------|
| 1 | 1 | 0 | OK |
| 2 | 1→2 | -1 | OK |
| 3 | 1→2→3 | -2 | Rotación Izquierda en 1 |
| 3 | 2→(1,3) | 0 | Balanceado |
| 4 | 2→(1,3→4) | -1 | OK |
| 5 | 2→(1,3→(4→5)) | -2 | Rotación Izquierda en 3 |
| 5 | 2→(1,(4→(3,5))) | 0 | Balanceado |
| 6 | 2→(1,(4→(3,5→6))) | -1 | OK |
| 7 | 2→(1,(4→(3,5→(6→7)))) | -2 | Rotación Izquierda en 5 |
| 7 | 2→(1,(4→(3,(6→(5,7))))) | 0 | Balanceado |

---

## Sección nueva: Comparación BST vs AVL

> [!warning] Problema del BST degenerado
> **BST con datos ordenados {1,2,3,4,5,6,7}:**
> - Altura: 7
> - Búsqueda: O(n)
> 
> **AVL con los mismos datos:**
> - Altura: 3
> - Búsqueda: O(log n)

---

## Ejercicios Propuestos

1. **Implementación completa**: Crear un AVL con inserción, eliminación y búsqueda.
2. **Visualización**: Dibujar el árbol después de cada inserción.
3. **Comparación**: Comparar rendimiento AVL vs BST normal con datos ordenados.
4. **De AVL a AVL**: Verificar si un árbol dado es un AVL válido.

---

## Referencias

- Sznajdleder, P. A. (2012). *Algoritmos a fondo*.
- Cormen, T. H., et al. (2009). *Introduction to Algorithms*, Cap. 13.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 3.
- Adelson-Velsky, G. M., & Landis, E. M. (1962). An algorithm for the organization of information.

---