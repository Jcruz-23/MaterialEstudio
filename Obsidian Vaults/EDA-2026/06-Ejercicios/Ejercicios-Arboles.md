---
title: "Ejercicios - Árboles"
date: 2026-03-24
type: ejercicio
status: active
subject: "Estructuras de Datos y Algoritmos"
tags:
  - ejercicio
  - arboles
  - BST
  - recorridos
  - EDA
aliases:
  - "Ejercicios Árboles"
  - "Práctica Árboles"
---

# Ejercicios — Árboles

> [!abstract] Sinopsis
> Ejercicios prácticos para dominar árboles binarios, árboles binarios de búsqueda (BST) y sus recorridos. Organizados por dificultad progresiva.

---

## Nivel Básico

### Ejercicio 1: Estructura de Nodo
**Objetivo**: Crear la estructura básica de un nodo de árbol.

Implementa una clase `NodoArbol` con:
- Atributo `dato` (entero)
- Referencias a `hijoIzquierdo` y `hijoDerecho`
- Constructor

```java
public class NodoArbol {
    int dato;
    NodoArbol hijoIzquierdo;
    NodoArbol hijoDerecho;
    
    public NodoArbol(int dato) {
        this.dato = dato;
        this.hijoIzquierdo = null;
        this.hijoDerecho = null;
    }
}
```

### Ejercicio 2: Contar Nodos
**Objetivo**: Implementar la función para contar nodos de un árbol.

```java
public static int contarNodos(NodoArbol nodo) {
    if (nodo == null) return 0;
    return 1 + contarNodos(nodo.hijoIzquierdo) + contarNodos(nodo.hijoDerecho);
}
```

**Complejidad**: O(n) temporal, O(h) espacial (h = altura del árbol)

### Ejercicio 3: Altura del Árbol
**Objetivo**: Calcular la altura de un árbol binario.

```java
public static int calcularAltura(NodoArbol nodo) {
    if (nodo == null) return -1;
    int alturaIzq = calcularAltura(nodo.hijoIzquierdo);
    int alturaDer = calcularAltura(nodo.hijoDerecho);
    return 1 + Math.max(alturaIzq, alturaDer);
}
```

**Complejidad**: O(n) temporal, O(h) espacial

---

## Nivel Intermedio

### Ejercicio 4: BST - Inserción
**Objetivo**: Implementar inserción en un Árbol Binario de Búsqueda.

```java
public class BST {
    NodoArbol raiz;
    
    public void insertar(int dato) {
        raiz = insertarRecursivo(raiz, dato);
    }
    
    private NodoArbol insertarRecursivo(NodoArbol actual, int dato) {
        if (actual == null) {
            return new NodoArbol(dato);
        }
        
        if (dato < actual.dato) {
            actual.hijoIzquierdo = insertarRecursivo(actual.hijoIzquierdo, dato);
        } else if (dato > actual.dato) {
            actual.hijoDerecho = insertarRecursivo(actual.hijoDerecho, dato);
        }
        
        return actual;
    }
}
```

**Complejidad**: O(h) temporal, O(h) espacial

### Ejercicio 5: BST - Búsqueda
**Objetivo**: Implementar búsqueda en un BST.

```java
public boolean buscar(int dato) {
    return buscarRecursivo(raiz, dato);
}

private boolean buscarRecursivo(NodoArbol actual, int dato) {
    if (actual == null) return false;
    if (dato == actual.dato) return true;
    if (dato < actual.dato) {
        return buscarRecursivo(actual.hijoIzquierdo, dato);
    } else {
        return buscarRecursivo(actual.hijoDerecho, dato);
    }
}
```

**Complejidad**: O(h) temporal, O(h) espacial

### Ejercicio 6: Recorrido Inorden
**Objetivo**: Implementar el recorrido inorden (izquierda, raíz, derecha).

```java
public void inorden(NodoArbol nodo) {
    if (nodo != null) {
        inorden(nodo.hijoIzquierdo);
        System.out.print(nodo.dato + " ");
        inorden(nodo.hijoDerecho);
    }
}
```

**Resultado en BST**: Los elementos se imprimen en orden ascendente.

### Ejercicio 7: Recorrido Preorden
**Objetivo**: Implementar el recorrido preorden (raíz, izquierda, derecha).

```java
public void preorden(NodoArbol nodo) {
    if (nodo != null) {
        System.out.print(nodo.dato + " ");
        preorden(nodo.hijoIzquierdo);
        preorden(nodo.hijoDerecho);
    }
}
```

### Ejercicio 8: Recorrido Postorden
**Objetivo**: Implementar el recorrido postorden (izquierda, derecha, raíz).

```java
public void postorden(NodoArbol nodo) {
    if (nodo != null) {
        postorden(nodo.hijoIzquierdo);
        postorden(nodo.hijoDerecho);
        System.out.print(nodo.dato + " ");
    }
}
```

---

## Nivel Avanzado

### Ejercicio 9: BST - Eliminación
**Objetivo**: Implementar eliminación en un BST con los tres casos.

```java
public void eliminar(int dato) {
    raiz = eliminarRecursivo(raiz, dato);
}

private NodoArbol eliminarRecursivo(NodoArbol actual, int dato) {
    if (actual == null) return null;
    
    if (dato == actual.dato) {
        // Caso 1: Nodo hoja
        if (actual.hijoIzquierdo == null && actual.hijoDerecho == null) {
            return null;
        }
        // Caso 2: Un solo hijo
        if (actual.hijoIzquierdo == null) return actual.hijoDerecho;
        if (actual.hijoDerecho == null) return actual.hijoIzquierdo;
        // Caso 3: Dos hijos
        int sucesor = encontrarMinimo(actual.hijoDerecho);
        actual.dato = sucesor;
        actual.hijoDerecho = eliminarRecursivo(actual.hijoDerecho, sucesor);
        return actual;
    }
    
    if (dato < actual.dato) {
        actual.hijoIzquierdo = eliminarRecursivo(actual.hijoIzquierdo, dato);
    } else {
        actual.hijoDerecho = eliminarRecursivo(actual.hijoDerecho, dato);
    }
    
    return actual;
}

private int encontrarMinimo(NodoArbol nodo) {
    while (nodo.hijoIzquierdo != null) {
        nodo = nodo.hijoIzquierdo;
    }
    return nodo.dato;
}
```

**Complejidad**: O(h) temporal, O(h) espacial

### Ejercicio 10: Verificar si es BST Válido
**Objetivo**: Determinar si un árbol binario es un BST válido.

```java
public boolean esBSTValido(NodoArbol nodo) {
    return esBSTValido(nodo, Integer.MIN_VALUE, Integer.MAX_VALUE);
}

private boolean esBSTValido(NodoArbol nodo, int min, int max) {
    if (nodo == null) return true;
    if (nodo.dato <= min || nodo.dato >= max) return false;
    return esBSTValido(nodo.hijoIzquierdo, min, nodo.dato) &&
           esBSTValido(nodo.hijoDerecho, nodo.dato, max);
}
```

### Ejercicio 11: Ancestro Común Más Bajo (LCA)
**Objetivo**: Encontrar el ancestro común más bajo de dos nodos en un BST.

```java
public NodoArbol encontrarLCA(NodoArbol raiz, int n1, int n2) {
    if (raiz == null) return null;
    
    if (raiz.dato > Math.max(n1, n2)) {
        return encontrarLCA(raiz.hijoIzquierdo, n1, n2);
    }
    if (raiz.dato < Math.min(n1, n2)) {
        return encontrarLCA(raiz.hijoDerecho, n1, n2);
    }
    
    return raiz;
}
```

### Ejercicio 12: Convertir BST a Lista Enlazada
**Objetivo**: Convertir un BST en una lista enlazada ordenada usando recorrido inorden.

```java
 NodoArbol prev = null;
 NodoArbol head = null;

public void convertirALista(NodoArbol nodo) {
    if (nodo == null) return;
    
    convertirALista(nodo.hijoIzquierdo);
    
    nodo.hijoIzquierdo = null;
    nodo.hijoDerecho = null;
    
    if (prev == null) {
        head = nodo;
    } else {
        prev.hijoDerecho = nodo;
    }
    prev = nodo;
    
    convertirALista(nodo.hijoDerecho);
}
```

---

## Ejercicios Teóricos

13. **Comparación**: ¿Cuál es la diferencia entre un árbol binario general y un BST? ¿Por qué el BST es más eficiente para búsquedas?

14. **Recorridos**: Dado el siguiente árbol, escribe los recorridos inorden, preorden y postorden:
```
        50
       /  \
      30   70
     /  \  /  \
    20  40 60  80
```

15. **Balanceo**: ¿Qué es un árbol balanceado? ¿Por qué es importante para mantener la complejidad O(log n)?

16. **Rotaciones**: Explica las rotaciones simples y dobles en un AVL. ¿Cuándo se aplican?

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **Puntero null**: No verificar si un nodo es null antes de acceder a sus hijos.
> 2. **Ciclos**: Crear referencias circulares entre nodos.
> 3. **BST inválido**: Insertar elementos que no mantienen la propiedad del BST.
> 4. **Stack overflow**: Usar recursión en árboles muy profundos sin optimización.

---

## Complejidad de Operaciones BST

| Operación | Mejor Caso | Peor Caso | Espacial |
|-----------|------------|-----------|----------|
| Inserción | O(log n) | O(n) | O(log n) |
| Búsqueda | O(log n) | O(n) | O(log n) |
| Eliminación | O(log n) | O(n) | O(log n) |
| Recorrido | O(n) | O(n) | O(h) |

---

## Referencias

- Cormen, T. H., et al. (2009). *Introduction to Algorithms*, Cap. 12-13.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 3.
- Goodrich, M. T., Tamassia, R., & Goldwasser, M. H. (2013). *Data Structures and Algorithms in Java*, Cap. 10.

---

> [!tip] Consejo de práctica
> Dibujá el árbol en papel antes de implementar la solución. Visualizar la estructura ayuda a entender los recorridos y operaciones.

---