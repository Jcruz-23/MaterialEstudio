---
title: "Clase 11: Árboles Binarios Generales y Recorridos DFS/BFS"
date: 2026-03-24
type: clase
status: active
clase: 11
parte: "IV - Ordenamiento y Árboles"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - arboles
  - binario
  - DFS
  - BFS
  - recorridos
  - EDA
aliases:
  - "Binary Trees"
  - "Tree Traversals"
---

# Clase 11: Árboles Binarios Generales y Recorridos DFS/BFS

> [!abstract] Sinopsis
> Se presenta la estructura de árbol binario como representación jerárquica de datos. Se implementan los recorridos DFS (preorden, inorden, postorden) y BFS (por niveles).

---

## Objetivos de Aprendizaje

- Comprender la terminología de árboles (raíz, hojas, nodos, altura, profundidad).
- Implementar un árbol binario genérico.
- Implementar recorridos DFS (preorden, inorden, postorden).
- Implementar recorrido BFS (por niveles).

---

## Terminología

| Término | Definición |
|---------|------------|
| **Raíz** | Nodo sin padre |
| **Hijo** | Nodo descendiente directo |
| **Padre** | Nodo ascendente directo |
| **Hojas** | Nodos sin hijos |
| **Altura** | Longitud del camino más largo desde la raíz |
| **Profundidad** | Longitud del camino desde la raíz hasta el nodo |

---

## Diagrama de Árbol Binario

```mermaid
graph TD
    A[1] --> B[2]
    A --> C[3]
    B --> D[4]
    B --> E[5]
    C --> F[6]
    C --> G[7]
    
    style A fill:#e74c3c
    style B fill:#3498db
    style C fill:#3498db
    style D fill:#2ecc71
    style E fill:#2ecc71
    style F fill:#2ecc71
    style G fill:#2ecc71
    
    A -.- |"Raíz"| A
    B -.- |"Hijo izq de 1"| B
    C -.- |"Hijo der de 1"| C
    D -.- |"Hoja"| D
    E -.- |"Hoja"| E
    F -.- |"Hoja"| F
    G -.- |"Hoja"| G
```

---

## Trace de Recorridos DFS

> [!example] Recorridos para árbol: {50, 30, 70, 20, 40, 60, 80}
> - **Preorden** (Raíz → Izq → Der): 50, 30, 20, 40, 70, 60, 80
> - **Inorden** (Izq → Raíz → Der): 20, 30, 40, 50, 60, 70, 80
> - **Postorden** (Izq → Der → Raíz): 20, 40, 30, 60, 80, 70, 50
> - **Por niveles** (BFS): 50, 30, 70, 20, 40, 60, 80

---

## Diagrama de Ejecución BFS con Cola

```mermaid
sequenceDiagram
    participant C as Cola
    participant N as Nodo
    
    C->>C: offer(50)
    loop Mientras cola no vacía
        C->>N: poll() → 50
        N-->>C: offer(30), offer(70)
        C->>N: poll() → 30
        N-->>C: offer(20), offer(40)
        C->>N: poll() → 70
        N-->>C: offer(60), offer(80)
    end
```

---

## Sección nueva: Aplicaciones de cada recorrido

> [!tip] ¿Cuándo usar cada recorrido?
> - **Preorden**: Copiar/clonar árbol, serialización
> - **Inorden**: En BST produce orden ascendente
> - **Postorden**: Eliminar árbol, evaluar expresiones
> - **BFS**: Buscar nivel más cercano, shortest path en grafos no ponderados

---

## Ejemplo adicional: Contar Hojas

```java
public int contarHojas(Nodo nodo) {
    if (nodo == null) return 0;
    if (nodo.izquierdo == null && nodo.derecho == null) return 1;
    return contarHojas(nodo.izquierdo) + contarHojas(nodo.derecho);
}
```

---

## Código de Ejemplo: Árbol Binario

```java
public class ArbolBinario<T> {
    
    private static class Nodo<T> {
        T dato;
        Nodo<T> izquierdo;
        Nodo<T> derecho;
        
        Nodo(T dato) {
            this.dato = dato;
            this.izquierdo = null;
            this.derecho = null;
        }
    }
    
    private Nodo<T> raiz;
    
    public ArbolBinario() {
        this.raiz = null;
    }
    
    public void insertar(T dato) {
        raiz = insertarRecursivo(raiz, dato);
    }
    
    private Nodo<T> insertarRecursivo(Nodo<T> actual, T dato) {
        if (actual == null) {
            return new Nodo<>(dato);
        }
        
        if (((Comparable<T>) dato).compareTo(actual.dato) < 0) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, dato);
        } else if (((Comparable<T>) dato).compareTo(actual.dato) > 0) {
            actual.derecho = insertarRecursivo(actual.derecho, dato);
        }
        
        return actual;
    }
    
    // ===== RECORRIDOS DFS =====
    
    /**
     * Preorden: Raíz → Izquierdo → Derecho
     */
    public void preorden() {
        System.out.print("Preorden: ");
        preordenRecursivo(raiz);
        System.out.println();
    }
    
    private void preordenRecursivo(Nodo<T> nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            preordenRecursivo(nodo.izquierdo);
            preordenRecursivo(nodo.derecho);
        }
    }
    
    /**
     * Inorden: Izquierdo → Raíz → Derecho
     * Para BST: produce orden ascendente
     */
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
    
    /**
     * Postorden: Izquierdo → Derecho → Raíz
     * Útil para eliminar árboles
     */
    public void postorden() {
        System.out.print("Postorden: ");
        postordenRecursivo(raiz);
        System.out.println();
    }
    
    private void postordenRecursivo(Nodo<T> nodo) {
        if (nodo != null) {
            postordenRecursivo(nodo.izquierdo);
            postordenRecursivo(nodo.derecho);
            System.out.print(nodo.dato + " ");
        }
    }
    
    // ===== RECORRIDO BFS =====
    
    /**
     * Por niveles (BFS usando cola)
     */
    public void porNiveles() {
        if (raiz == null) return;
        
        java.util.Queue<Nodo<T>> cola = new java.util.LinkedList<>();
        cola.offer(raiz);
        
        System.out.print("Por niveles: ");
        while (!cola.isEmpty()) {
            Nodo<T> actual = cola.poll();
            System.out.print(actual.dato + " ");
            
            if (actual.izquierdo != null) cola.offer(actual.izquierdo);
            if (actual.derecho != null) cola.offer(actual.derecho);
        }
        System.out.println();
    }
    
    public boolean contiene(T dato) {
        return contieneRecursivo(raiz, dato);
    }
    
    private boolean contieneRecursivo(Nodo<T> nodo, T dato) {
        if (nodo == null) return false;
        
        if (((Comparable<T>) dato).compareTo(nodo.dato) == 0) {
            return true;
        } else if (((Comparable<T>) dato).compareTo(nodo.dato) < 0) {
            return contieneRecursivo(nodo.izquierdo, dato);
        } else {
            return contieneRecursivo(nodo.derecho, dato);
        }
    }
    
    public int altura() {
        return alturaRecursiva(raiz);
    }
    
    private int alturaRecursiva(Nodo<T> nodo) {
        if (nodo == null) return -1;
        
        int altIzq = alturaRecursiva(nodo.izquierdo);
        int altDer = alturaRecursiva(nodo.derecho);
        
        return 1 + Math.max(altIzq, altDer);
    }
    
    public int contarNodos() {
        return contarNodosRecursivo(raiz);
    }
    
    private int contarNodosRecursivo(Nodo<T> nodo) {
        if (nodo == null) return 0;
        return 1 + contarNodosRecursivo(nodo.izquierdo) 
                 + contarNodosRecursivo(nodo.derecho);
    }
    
    public static void main(String[] args) {
        ArbolBinario<Integer> arbol = new ArbolBinario<>();
        
        // Insertar nodos
        int[] datos = {50, 30, 70, 20, 40, 60, 80};
        for (int dato : datos) {
            arbol.insertar(dato);
        }
        
        // Recorridos
        arbol.preorden();
        arbol.inorden();
        arbol.postorden();
        arbol.porNiveles();
        
        System.out.println("Altura: " + arbol.altura());
        System.out.println("Nodos: " + arbol.contarNodos());
        System.out.println("¿Contiene 40? " + arbol.contiene(40));
    }
}
```

---

## Complejidad

| Operación | Temporal (BST balanceado) | Temporal (BST degenerado) | Espacial |
|-----------|---------------------------|---------------------------|----------|
| Inserción | O(log n) | O(n) | O(log n) |
| Búsqueda | O(log n) | O(n) | O(log n) |
| Recorrido | O(n) | O(n) | O(n) |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **No manejar null**: Siempre verificar si el nodo actual es null antes de acceder.
> 2. **Ciclos**: Un nodo apuntándose a sí mismo causa recursión infinita.
> 3. **Confundir inorden con preorden**: El orden importa según el uso.
> 4. **Stack overflow**: Árboles muy degenerados pueden causar problemas de pila.

---

## Ejercicios Propuestos

1. **Recorridos**: Dado un árbol, escribir los recorridos preorden, inorden y postorden.
2. **Altura**: Implementar un método para calcular la altura del árbol.
3. **Contar hojas**: Implementar un método que cuente el número de hojas.
4. **Simétrico**: Verificar si un árbol es simétrico (espejo de sí mismo).
5. **Contar nodos**: Implementar un método que cuente el número total de nodos.

---

## Referencias

- Sznajdleder, P. A. (2012). *Algoritmos a fondo*, Cap. 20.6.
- Cormen, T. H., et al. (2009). *Introduction to Algorithms*, Cap. 12.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 4.
- Goodrich, M. T., et al. (2013). *Data Structures and Algorithms in Java*, Cap. 6.

---
