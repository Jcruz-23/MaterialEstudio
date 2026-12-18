---
title: "Clase 9: Pilas y Colas Enlazadas y Listas Dobles"
date: 2026-03-24
type: clase
status: active
clase: 9
parte: "III - Lineales"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - lineales
  - pila
  - cola
  - lista-doble
  - linked-list
  - EDA
aliases:
  - "Listas Dobles"
  - "Doubly Linked List"
---

# Clase 9: Pilas y Colas Enlazadas y Listas Dobles

> [!abstract] Sinopsis
> Se implementan pilas y colas usando listas enlazadas para evitar las limitaciones de tamaño fijo. Se presenta la lista doblemente enlazada que permite traversal en ambas direcciones.

---

## Objetivos de Aprendizaje

- Implementar pilas y colas con listas enlazadas.
- Comprender la lista doblemente enlazada y sus ventajas.
- Implementar una lista doble completa con operaciones en ambas direcciones.
- Comparar listas simples vs. dobles.

---

## Diagrama de Lista Doble

```mermaid
graph LR
    A[null ← Nodo 1 →] --> B[← Nodo 2 →]
    B --> C[← Nodo 3 →]
    C --> D[→ Nodo 4 → null]
    
    style A fill:#9b59b6
    style B fill:#9b59b6
    style C fill:#9b59b6
    style D fill:#9b59b6
```

---

## Código de Ejemplo: Pila con Lista Enlazada

> [!quote] Implementación según Sznajdleder (Cap. 11.6.1)
> "Implementaremos la pila sobre una lista enlazada para la cual solo desarrollaremos dos operaciones: poner (apilar un elemento) y sacar (obtener y eliminar un elemento de la pila)."

```java
public class PilaEnlazada<T> {
    
    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        
        Nodo(T dato) {
            this.dato = dato;
        }
    }
    
    private Nodo<T> tope;
    private int tamanio;
    
    public PilaEnlazada() {
        this.tope = null;
        this.tamanio = 0;
    }
    
    // Operación poner (push) - O(1)
    public void push(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamanio++;
    }
    
    // Operación sacar (pop) - O(1)
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía");
        }
        T dato = tope.dato;
        tope = tope.siguiente;
        tamanio--;
        return dato;
    }
    
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía");
        }
        return tope.dato;
    }
    
    public boolean isEmpty() {
        return tope == null;
    }
    
    public int size() {
        return tamanio;
    }
}
```

---

## Código de Ejemplo: Lista Doblemente Enlazada

```java
public class ListaDoble<T> {
    
    private static class Nodo<T> {
        T dato;
        Nodo<T> anterior;
        Nodo<T> siguiente;
        
        Nodo(T dato) {
            this.dato = dato;
        }
    }
    
    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int tamanio;
    
    public ListaDoble() {
        this.cabeza = null;
        this.cola = null;
        this.tamanio = 0;
    }
    
    /**
     * Inserta al inicio.
     * Temporal: O(1)
     */
    public void insertarInicio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }
        tamanio++;
    }
    
    /**
     * Inserta al final.
     * Temporal: O(1) con puntero a cola
     */
    public void insertarFinal(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cola == null) {
            cabeza = cola = nuevo;
        } else {
            nuevo.anterior = cola;
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        tamanio++;
    }
    
    /**
     * Elimina desde el inicio.
     * Temporal: O(1)
     */
    public T eliminarInicio() {
        if (isEmpty()) {
            throw new IllegalStateException("Lista vacía");
        }
        T dato = cabeza.dato;
        if (cabeza == cola) {
            cabeza = cola = null;
        } else {
            cabeza = cabeza.siguiente;
            cabeza.anterior = null;
        }
        tamanio--;
        return dato;
    }
    
    /**
     * Elimina desde el final.
     * Temporal: O(1) con puntero a cola
     */
    public T eliminarFinal() {
        if (isEmpty()) {
            throw new IllegalStateException("Lista vacía");
        }
        T dato = cola.dato;
        if (cabeza == cola) {
            cabeza = cola = null;
        } else {
            cola = cola.anterior;
            cola.siguiente = null;
        }
        tamanio--;
        return dato;
    }
    
    /**
     * Elimina un nodo específico.
     * Temporal: O(n)
     */
    public boolean eliminar(T dato) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato)) {
                if (actual == cabeza) {
                    eliminarInicio();
                } else if (actual == cola) {
                    eliminarFinal();
                } else {
                    actual.anterior.siguiente = actual.siguiente;
                    actual.siguiente.anterior = actual.anterior;
                }
                tamanio--;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }
    
    /**
     * Recorrido inverso.
     * Temporal: O(n)
     */
    public void imprimirInverso() {
        Nodo<T> actual = cola;
        System.out.print("[");
        while (actual != null) {
            System.out.print(actual.dato);
            if (actual.anterior != null) System.out.print(" ← ");
            actual = actual.anterior;
        }
        System.out.println("]");
    }
    
    public boolean isEmpty() {
        return tamanio == 0;
    }
    
    public int size() {
        return tamanio;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Nodo<T> actual = cabeza;
        while (actual != null) {
            sb.append(actual.dato);
            if (actual.siguiente != null) sb.append(" ↔ ");
            actual = actual.siguiente;
        }
        sb.append("]");
        return sb.toString();
    }
}
```

---

## Sección nueva: Ventajas de Lista Doble sobre Simple

> [!info] Comparación
> | Característica | Lista Simple | Lista Doble |
> |----------------|--------------|-------------|
> | Nodos por nodo | 1 puntero | 2 punteros |
> | Inserción al final | O(n) | O(1) con puntero a cola |
> | Eliminación al final | O(n) | O(1) |
> | Recorrido inverso | O(n) con recursión | O(n) iterativo |
> | Memoria | Menos | Más (doble puntero) |

---

## Sección nueva: Cola con Lista Circular (Sznajdleder, Cap. 11.7.2)

> [!quote] Implementación según Sznajdleder
> "Para implementar la estructura cola, necesitamos una lista enlazada con dos punteros: uno al primer nodo y uno al último. Justamente, esta característica la encontramos en una lista circular."

```mermaid
graph LR
    subgraph "Lista circular vacía"
        P1[p → NULL]
    end
    subgraph "Lista circular con 1 elemento"
        P2[p → 3|•] -->|环形| P2
    end
    subgraph "Lista circular con 3 elementos"
        P3[p → 3|•] --> N5[5|•] --> N8[8|•] -->|环形| P3
    end
```

---

## Complejidad

| Operación | Pila Enlazada | Cola Enlazada | Lista Doble |
|-----------|---------------|---------------|-------------|
| `push/enqueue/insertarInicio` | O(1) | O(1) | O(1) |
| `pop/dequeue/eliminarInicio` | O(1) | O(1) | O(1) |
| `insertarFinal` | — | O(n)* | O(1) |
| `eliminarFinal` | — | O(n) | O(1) |
| `buscar` | O(n) | O(n) | O(n) |

> *O(1) si se mantiene puntero a cola.

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **Romper enlace doble**: Al insertar/eliminar en lista doble, actualizar AMBOS punteros (anterior y siguiente).
> 2. **Olvidar actualización de cola**: Si insertás al final, actualizar `cola`.
> 3. **Ciclos dobles**: Un nodo apuntándose a sí mismo en ambas direcciones.
> 4. **No limpiar referencias**: Al eliminar, setear tanto `anterior` como `siguiente` a null.

---

## Ejercicios Propuestos

1. **Pila enlazada**: Implementar una pila completa con lista enlazada.
2. **Cola enlazada**: Implementar una cola completa con lista enlazada.
3. **Lista doble**: Implementar inserción en posición específica de una lista doble.
4. **Reversión**: Invertir una lista doblemente enlazada in-place.

---

## Referencias

- Goodrich, M. T., et al. (2013). *Data Structures and Algorithms in Java*, Cap. 3-4.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 1.
- Java LinkedList: https://docs.oracle.com/javase/8/docs/api/java/util/LinkedList.html

---
