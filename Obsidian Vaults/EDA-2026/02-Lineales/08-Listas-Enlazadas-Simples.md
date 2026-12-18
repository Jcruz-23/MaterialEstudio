---
title: "Clase 8: Listas Enlazadas Simples y la Memoria Flexible"
date: 2026-03-24
type: clase
status: active
clase: 8
parte: "III - Lineales"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - lineales
  - lista-enlazada
  - singly-linked
  - memoria-dinamica
  - EDA
aliases:
  - "Linked List"
  - "Lista Simplemente Enlazada"
---

# Clase 8: Listas Enlazadas Simples y la Memoria Flexible

> [!abstract] Sinopsis
> Se presenta la lista enlazada como alternativa dinámica a los arreglos. Se implementa una lista simplemente enlazada con operaciones de inserción, eliminación y búsqueda, analizando ventajas y desventajas frente a arreglos.

---

## Objetivos de Aprendizaje

- Comprender la estructura de nodos enlazados.
- Implementar una lista simplemente enlazada completa.
- Comparar listas enlazadas vs. arreglos en diferentes escenarios.
- Entender la gestión de memoria dinámica en Java.

---

## Diagrama de la Estructura

```mermaid
graph LR
    A[Nodo 1: 10] --> B[Nodo 2: 20]
    B --> C[Nodo 3: 30]
    C --> D[Nodo 4: 40]
    D --> E[null]
    
    style A fill:#3498db
    style B fill:#3498db
    style C fill:#3498db
    style D fill:#3498db
    style E fill:#95a5a6
```

---

## Trace de Inserción al Inicio

> [!example] Insertar 20 al inicio (Sznajdleder, Cap. 11.5)

| Paso | Operación | Lista resultante |
|------|-----------|------------------|
| 1 | `nuevo.siguiente = cabeza` | [20] → [10] → [30] → null |
| 2 | `cabeza = nuevo` | cabeza → [20] → [10] → [30] → null |

```mermaid
sequenceDiagram
    participant L as Lista
    participant N as Nuevo Nodo(20)
    
    Note over L: cabeza → [10|•] → [30|•] → null
    L->>N: nuevo.siguiente = cabeza
    Note over N: [20|•] → [10|•]
    L->>L: cabeza = nuevo
    Note over L: cabeza → [20|•] → [10|•] → [30|•] → null
```

---

## Trace de Eliminación

> [!example] Eliminar nodo con valor 20 (Sznajdleder, Cap. 11.5.5)

| Paso | Operación | Estado |
|------|-----------|--------|
| 1 | `aux = cabeza` (10) | 10 ≠ 20, avanzar |
| 2 | `ant = nodo(10)`, `aux = nodo(20)` | Encontrado |
| 3 | `ant.siguiente = aux.siguiente` | [10] → [30] → null |
| 4 | `free(aux)` | Nodo 20 liberado |

```mermaid
sequenceDiagram
    participant L as Lista
    
    Note over L: cabeza → [10|•] → [20|•] → [30|•] → null
    Note over L: Eliminar 20
    L->>L: actual = cabeza (10)
    Note over L: 10 ≠ 20, avanzar
    L->>L: actual = nodo(10), siguiente = nodo(20)
    Note over L: actual.siguiente.siguiente = nodo(30)
    Note over L: cabeza → [10|•] → [30|•] → null
```

---

## Trace de Inserción Ordenada (Sznajdleder, Cap. 11.5.6)

> [!example] Insertar valor 10 en lista ordenada {5, 7, 9, 12}

| Paso | Operación | Lista resultante |
|------|-----------|------------------|
| 1 | Recorrer hasta encontrar primer mayor que 10 | ant → nodo(9), aux → nodo(12) |
| 2 | `nuevo.siguiente = aux` | [10] → [12] |
| 3 | `ant.siguiente = nuevo` | [5] → [7] → [9] → [10] → [12] |

**Casos particulares:**
- Si el valor es **menor que el primero**: insertar al inicio, modificar `p`
- Si el valor es **mayor que el último**: insertar al final, `ant` apunta al último

---

## Código de Ejemplo: Lista Enlazada Simple

```java
public class ListaEnlazada<T> {
    
    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        
        Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }
    
    private Nodo<T> cabeza;
    private int tamanio;
    
    public ListaEnlazada() {
        this.cabeza = null;
        this.tamanio = 0;
    }
    
    /**
     * Inserta al inicio de la lista.
     * Temporal: O(1)
     */
    public void insertarInicio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        tamanio++;
    }
    
    /**
     * Inserta al final de la lista.
     * Temporal: O(n)
     */
    public void insertarFinal(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamanio++;
    }
    
    /**
     * Inserta en posición específica.
     * Temporal: O(n)
     */
    public void insertarEn(int posicion, T dato) {
        if (posicion < 0 || posicion > tamanio) {
            throw new IndexOutOfBoundsException("Posición: " + posicion);
        }
        if (posicion == 0) {
            insertarInicio(dato);
            return;
        }
        Nodo<T> nuevo = new Nodo<>(dato);
        Nodo<T> actual = cabeza;
        for (int i = 0; i < posicion - 1; i++) {
            actual = actual.siguiente;
        }
        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
        tamanio++;
    }
    
    /**
     * Elimina el primer nodo con el dato especificado.
     * Temporal: O(n)
     */
    public boolean eliminar(T dato) {
        if (cabeza == null) return false;
        
        if (cabeza.dato.equals(dato)) {
            cabeza = cabeza.siguiente;
            tamanio--;
            return true;
        }
        
        Nodo<T> actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.dato.equals(dato)) {
                actual.siguiente = actual.siguiente.siguiente;
                tamanio--;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }
    
    /**
     * Busca un dato en la lista.
     * Temporal: O(n)
     */
    public boolean contiene(T dato) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato)) {
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }
    
    /**
     * Retorna el dato en la posición especificada.
     * Temporal: O(n)
     */
    public T obtener(int posicion) {
        if (posicion < 0 || posicion >= tamanio) {
            throw new IndexOutOfBoundsException("Posición: " + posicion);
        }
        Nodo<T> actual = cabeza;
        for (int i = 0; i < posicion; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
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
            if (actual.siguiente != null) sb.append(" → ");
            actual = actual.siguiente;
        }
        sb.append("]");
        return sb.toString();
    }
}
```

---

## Comparación: Arreglo vs. Lista Enlazada

| Característica | Arreglo | Lista Enlazada |
|----------------|---------|----------------|
| **Tamaño** | Fijo (estático) | Dinámico |
| **Acceso por índice** | O(1) | O(n) |
| **Inserción al inicio** | O(n) | O(1) |
| **Inserción al final** | O(1)* | O(n) |
| **Eliminación al inicio** | O(n) | O(1) |
| **Memoria** | Contigua | Dispersa (con punteros) |
| **Cache-friendly** | Sí | No |

> *O(1) si hay espacio; O(n) si hay que redimensionar.

---

## Complejidad

| Operación | Temporal | Espacial |
|-----------|----------|----------|
| `insertarInicio` | O(1) | O(1) |
| `insertarFinal` | O(n) | O(1) |
| `insertarEn` | O(n) | O(1) |
| `eliminar` | O(n) | O(1) |
| `contiene` | O(n) | O(1) |
| `obtener` | O(n) | O(1) |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **Perder la cabeza**: Si no guardás la referencia al siguiente antes de eliminar, perdés la lista completa.
> 2. **NullPointer**: No verificar si `cabeza` es null antes de operar.
> 3. **Bucle infinito**: Un nodo apuntando a sí mismo o a un nodo anterior.
> 4. **Memory leak**: En Java, eliminar un nodo no lo libera inmediatamente; el GC se encarga, pero debés perder todas las referencias.

---

## Ejemplo Resuelto: Recorrer Lista Recursivamente (Sznajdleder, Cap. 17.3)

```java
// Versión recursiva de mostrar lista
void mostrar(Nodo p) {
    System.out.println(p.valor);
    if (p.sig != null) {
        mostrar(p.sig);
    }
}
```

> [!tip] Recorrer de atrás hacia adelante
> Si movemos el `System.out.println` **después** de la llamada recursiva, la lista se muestra en orden inverso.

---

## Ejemplo Resuelto: Determinar Elementos en Común (Sznajdleder, Prob. 11.1)

```java
// Dados dos conjuntos A y B, mostrar elementos de B que están en A
ListaEnlazada<Integer> lista = new ListaEnlazada<>();

// Ingresar conjunto A
int v;
do {
    v = scanner.nextInt();
    if (v != 0) lista.insertarFinal(v);
} while (v != 0);

// Verificar elementos del conjunto B
do {
    v = scanner.nextInt();
    if (v != 0) {
        if (lista.contiene(v)) {
            System.out.println(v + " ya estaba");
        } else {
            System.out.println(v + " no estaba");
        }
    }
} while (v != 0);
```

---

## Ejemplo Resuelto: Conjunto C = A - B (Sznajdleder, Prob. 11.2)

```java
// Eliminar de A los elementos que están en B
ListaEnlazada<Integer> lista = new ListaEnlazada<>();

// Agregar elementos de A
int v;
do {
    v = scanner.nextInt();
    if (v != 0) lista.insertarFinal(v);
} while (v != 0);

// Eliminar elementos de B
do {
    v = scanner.nextInt();
    if (v != 0) lista.eliminar(v);
} while (v != 0);

// Mostrar resultado (A - B)
System.out.println("C = A - B: " + lista);
```

---

## Ejercicios Propuestos

1. **Invertir lista**: Implementá un método para invertir una lista enlazada in-place.
2. **Detectar ciclo**: Usá el algoritmo de Floyd (tortuga y liebre) para detectar ciclos.
3. **Merge ordenado**: Fusión de dos listas ordenadas en una lista ordenada.
4. **Eliminar duplicados**: Eliminar nodos duplicados de una lista ordenada.
5. **Recorrido recursivo**: Implementar mostrar() de forma recursiva (Sznajdleder, Cap. 17.3).

---

## Referencias

- Sznajdleder, P. A. (2012). *Algoritmos a fondo*, Cap. 11.5, 17.3.
- Goodrich, M. T., et al. (2013). *Data Structures and Algorithms in Java*, Cap. 3.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 1.
- Oracle Java Collections: https://docs.oracle.com/javase/8/docs/api/java/util/LinkedList.html

---
