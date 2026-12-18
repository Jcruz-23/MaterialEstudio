---
title: "Clase 7: Pilas y Colas con Arreglos Estáticos y Cola Circular"
date: 2026-03-24
type: clase
status: active
clase: 7
parte: "III - Lineales"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - lineales
  - pila
  - cola
  - arreglo
  - circular
  - ADT
  - EDA
aliases:
  - "Pilas y Colas"
  - "Stack Queue Array"
---

# Clase 7: Pilas y Colas con Arreglos Estáticos y Cola Circular

> [!abstract] Sinopsis
> Se implementan las estructuras de datos lineales más fundamentales (Pila y Cola) usando arreglos estáticos. Se estudia la cola circular como solución al problema del desplazamiento de elementos.

---

## Objetivos de Aprendizaje

- Comprender el ADT Pila (Stack) y sus operaciones.
- Comprender el ADT Cola (Queue) y sus operaciones.
- Implementar ambas estructuras con arreglos estáticos.
- Implementar la Cola Circular para optimizar el uso de memoria.

---

## Diagrama de Estructuras

> [!quote] Analogía de Pila (Sznajdleder, Cap. 11.6)
> "Fácilmente podemos visualizar una pila si pensamos, por ejemplo, en una pila de libros. Tomamos uno (A) y lo colocamos frente a nosotros. Luego tomamos otro (B) y lo colocamos encima de A. Luego tomamos otro libro más (C) y lo colocamos encima de B. En la cima de la pila siempre quedará ubicado el último libro que apilamos."

> [!quote] Analogía de Cola (Sznajdleder, Cap. 11.7)
> "Basta con imaginar la cola que se forma en la caja de un supermercado donde la cajera atiende a los clientes respetando el orden de llegada; por lo tanto, el primero que llegó también será el primero en ser atendido y en salir."

```mermaid
graph LR
    subgraph "Pila (LIFO)"
        A[Tope] --> B[Elemento 2]
        B --> C[Elemento 1]
        C --> D[Base]
    end
    
    subgraph "Cola (FIFO)"
        E[Frente] --> F[Elemento 1]
        F --> G[Elemento 2]
        G --> H[Final]
    end
    
    subgraph "Cola Circular"
        I[front] -->|环形| J[Elementos]
        J -->|环形| K[rear]
        K -->|环形| I
    end
```

---

## Trace de Operaciones Push/Pop

> [!example] Operaciones en Pila (Sznajdleder, Cap. 11.6.2)
> Insertar {3, 2, 1} y luego extraer:

| Operación | Pila después | Elemento retornado |
|-----------|--------------|-------------------|
| push(3) | [3] | — |
| push(2) | [2, 3] | — |
| push(1) | [1, 2, 3] | — |
| pop() | [2, 3] | 1 |
| pop() | [3] | 2 |
| pop() | [] | 3 |

```mermaid
graph TD
    subgraph "Push(3), Push(2), Push(1)"
        A1["p → NULL"] -->|Push(3)| A2["p → [3|•] → NULL"]
        A2 -->|Push(2)| A3["p → [2|•] → [3|•] → NULL"]
        A3 -->|Push(1)| A4["p → [1|•] → [2|•] → [3|•] → NULL"]
    end
    subgraph "Pop()"
        A4 -->|Pop() → 1| A5["p → [2|•] → [3|•] → NULL"]
        A5 -->|Pop() → 2| A6["p → [3|•] → NULL"]
        A6 -->|Pop() → 3| A1
    end
```

---

## Trace de Cola Circular

> [!example] Operaciones en Cola (Sznajdleder, Cap. 11.7.2)
> Insertar {3, 5, 8} y luego extraer:

| Operación | Cola después | Elemento retornado |
|-----------|--------------|-------------------|
| enqueue(3) | [3] | — |
| enqueue(5) | [3, 5] | — |
| enqueue(8) | [3, 5, 8] | — |
| dequeue() | [5, 8] | 3 |
| dequeue() | [8] | 5 |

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

## Código de Ejemplo: Pila con Arreglo

```java
public class PilaArreglo<T> {
    private T[] elementos;
    private int tope;
    private static final int CAPACIDAD_DEFAULT = 10;

    @SuppressWarnings("unchecked")
    public PilaArreglo() {
        this.elementos = (T[]) new Object[CAPACIDAD_DEFAULT];
        this.tope = 0;
    }

    @SuppressWarnings("unchecked")
    public PilaArreglo(int capacidad) {
        this.elementos = (T[]) new Object[capacidad];
        this.tope = 0;
    }

    /**
     * Agrega un elemento al tope de la pila.
     * Temporal: O(1) amortizado
     */
    public void push(T elemento) {
        if (tope == elementos.length) {
            expandir();
        }
        elementos[tope++] = elemento;
    }

    /**
     * Remueve y retorna el elemento del tope.
     * Temporal: O(1)
     */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía");
        }
        T elemento = elementos[--tope];
        elementos[tope] = null;
        return elemento;
    }

    /**
     * Retorna el elemento del tope sin removerlo.
     * Temporal: O(1)
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía");
        }
        return elementos[tope - 1];
    }

    public boolean isEmpty() {
        return tope == 0;
    }

    public int size() {
        return tope;
    }

    @SuppressWarnings("unchecked")
    private void expandir() {
        T[] nuevo = (T[]) new Object[elementos.length * 2];
        System.arraycopy(elementos, 0, nuevo, 0, elementos.length);
        this.elementos = nuevo;
    }
}
```

---

## Código de Ejemplo: Cola Circular con Arreglo

```java
public class ColaCircular<T> {
    private T[] elementos;
    private int frente;
    private int finalCola;
    private int tamanio;
    private static final int CAPACIDAD_DEFAULT = 10;

    @SuppressWarnings("unchecked")
    public ColaCircular() {
        this.elementos = (T[]) new Object[CAPACIDAD_DEFAULT];
        this.frente = 0;
        this.finalCola = -1;
        this.tamanio = 0;
    }

    /**
     * Agrega un elemento al final de la cola.
     * Temporal: O(1)
     */
    public void enqueue(T elemento) {
        if (isFull()) {
            throw new IllegalStateException("Cola llena");
        }
        finalCola = (finalCola + 1) % elementos.length;
        elementos[finalCola] = elemento;
        tamanio++;
    }

    /**
     * Remueve y retorna el elemento del frente.
     * Temporal: O(1)
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Cola vacía");
        }
        T elemento = elementos[frente];
        elementos[frente] = null;
        frente = (frente + 1) % elementos.length;
        tamanio--;
        return elemento;
    }

    /**
     * Retorna el elemento del frente sin removerlo.
     * Temporal: O(1)
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Cola vacía");
        }
        return elementos[frente];
    }

    public boolean isEmpty() {
        return tamanio == 0;
    }

    public boolean isFull() {
        return tamanio == elementos.length;
    }

    public int size() {
        return tamanio;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < tamanio; i++) {
            int indice = (frente + i) % elementos.length;
            sb.append(elementos[indice]);
            if (i < tamanio - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
```

---

## Ejemplo Resuelto: Evaluación de Expresiones Postfijas

> [!example] Evaluación con Pila
> Expresión: `3 4 + 2 *`

| Paso | Token | Pila | Operación |
|------|-------|------|-----------|
| 1 | 3 | [3] | Push 3 |
| 2 | 4 | [3, 4] | Push 4 |
| 3 | + | [7] | Pop 4, Pop 3, Push 3+4=7 |
| 4 | 2 | [7, 2] | Push 2 |
| 5 | * | [14] | Pop 2, Pop 7, Push 7*2=14 |

**Resultado: 14**

---

## Ejemplo Resuelto: Verificación de Paréntesis Balanceados

> [!example] Uso de Pila
> Entrada: `{[()]}`

| Paso | Carácter | Pila | Acción |
|------|----------|------|--------|
| 1 | { | [{] | Push |
| 2 | [ | [{, [] | Push |
| 3 | ( | [{, [, (] | Push |
| 4 | ) | [{, [] | Pop ( — coincide con ( |
| 5 | ] | [{] | Pop [ — coincide con [ |
| 6 | } | [] | Pop { — coincide con { |

**Resultado: Balanceado ✓**

---

## Ejemplo Resuelto: Mostrar Valores en Orden Inverso (Sznajdleder, Prob. 11.3)

```java
// Ingresar valores hasta 0, mostrar en orden inverso
Scanner scanner = new Scanner(System.in);
PilaArreglo<Integer> pila = new PilaArreglo<>();

int v;
do {
    System.out.print("Ingrese un valor (0 para salir): ");
    v = scanner.nextInt();
    if (v != 0) pila.push(v);
} while (v != 0);

System.out.println("Orden inverso:");
while (!pila.isEmpty()) {
    System.out.println(pila.pop());
}
```

---

## Complejidad

| Operación | Pila (Arreglo) | Cola Circular | Cola Lineal (sin circular) |
|-----------|----------------|---------------|----------------------------|
| `push/enqueue` | O(1) amortizado | O(1) | O(n) (desplazamiento) |
| `pop/dequeue` | O(1) | O(1) | O(1) |
| `peek` | O(1) | O(1) | O(1) |
| `isEmpty` | O(1) | O(1) | O(1) |
| Espacial | O(n) | O(n) | O(n) |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **Cola lineal sin circular**: Cada `dequeue` requiere desplazar todos los elementos → O(n).
> 2. **Desbordamiento de pila**: No expandir el arreglo cuando está lleno.
> 3. **Confundir frente y final**: En cola circular, el frente puede estar después del final (índices rotativos).
> 4. **No limpiar referencias**: Al hacer `pop`/`dequeue`, setear el slot a `null` para evitar memory leaks.

---

## Ejercicios Propuestos

1. **Paréntesis balanceados**: Usá una pila para verificar si una expresión tiene paréntesis balanceados.
2. **Cola de impresión**: Simulá una cola de impresión con 5 trabajos.
3. **Evaluación de postfijo**: Implementá un evaluador de expresiones en notación postfija usando pila.
4. **Cola circular**: Testear la cola circular con más inserciones que la capacidad del arreglo.
5. **Orden inverso**: Ingresar valores hasta 0 y mostrar en orden inverso (Sznajdleder, Prob. 11.3).

---

## Referencias

- Sznajdleder, P. A. (2012). *Algoritmos a fondo*, Cap. 11.6-11.7.
- Goodrich, M. T., et al. (2013). *Data Structures and Algorithms in Java*, Cap. 6.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 1.
- Java Stack Documentation: https://docs.oracle.com/javase/8/docs/api/java/util/Stack.html
- Java Queue Documentation: https://docs.oracle.com/javase/8/docs/api/java/util/Queue.html

---
