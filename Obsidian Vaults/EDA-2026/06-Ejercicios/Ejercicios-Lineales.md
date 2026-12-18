---
title: "Ejercicios - Lineales"
date: 2026-03-24
type: ejercicios
status: active
subject: "Estructuras de Datos y Algoritmos"
difficulty: "varias"
tags:
  - ejercicios
  - lineales
  - pila
  - cola
  - lista-enlazada
  - EDA
aliases:
  - "Ejercicios Lineales"
---

# Ejercicios - Lineales

> [!abstract] Sinopsis
> Ejercicios de práctica para dominar las estructuras de datos lineales: pilas, colas y listas enlazadas.

---

## Nivel Básico

### Ejercicio 1: Paréntesis Balanceados
**Objetivo**: Verificar si una expresión tiene paréntesis balanceados usando pila.

**Instrucciones**:
1. Implementar función `esBalanceado(String expr)`
2. Usar pila para guardar paréntesis de apertura
3. Verificar que cada cierre coincida con el último abierto

```java
public static boolean esBalanceado(String expr) {
    Pila<Character> pila = new Pila<>();
    
    for (char c : expr.toCharArray()) {
        if (c == '(' || c == '[' || c == '{') {
            pila.push(c);
        } else if (c == ')' || c == ']' || c == '}') {
            if (pila.isEmpty()) return false;
            char tope = pila.pop();
            if (!coinciden(tope, c)) return false;
        }
    }
    
    return pila.isEmpty();
}

private static boolean coinciden(char apertura, char cierre) {
    return (apertura == '(' && cierre == ')')
        || (apertura == '[' && cierre == ']')
        || (apertura == '{' && cierre == '}');
}
```

**Casos de prueba**:
- `"()"` → true
- `"[()]"` → true
- `"((())"` → false
- `"([)]"` → false

---

### Ejercicio 2: Invertir Cadena
**Objetivo**: Invertir una cadena usando pila.

**Instrucciones**:
1. Implementar `invertirCadena(String s)`
2. Usar pila para invertir el orden de caracteres

```java
public static String invertirCadena(String s) {
    Pila<Character> pila = new Pila<>();
    for (char c : s.toCharArray()) {
        pila.push(c);
    }
    
    StringBuilder sb = new StringBuilder();
    while (!pila.isEmpty()) {
        sb.append(pila.pop());
    }
    return sb.toString();
}
```

---

## Nivel Intermedio

### Ejercicio 3: Cola de Impresión
**Objetivo**: Simular una cola de impresión.

**Instrucciones**:
1. Crear una cola de trabajos de impresión
2. Implementar: agregar trabajo, imprimir siguiente, ver siguiente
3. Mostrar el estado de la cola después de cada operación

```java
public class ColaImpresion {
    private ColaCircular<String> cola;
    
    public ColaImpresion() {
        cola = new ColaCircular<>();
    }
    
    public void agregarTrabajo(String documento) {
        cola.enqueue(documento);
        System.out.println("Agregado: " + documento);
    }
    
    public void imprimirSiguiente() {
        if (cola.isEmpty()) {
            System.out.println("No hay trabajos en cola");
        } else {
            String documento = cola.dequeue();
            System.out.println("Imprimiendo: " + documento);
        }
    }
}
```

---

### Ejercicio 4: Eliminar Duplicados
**Objetivo**: Eliminar duplicados de una lista enlazada.

**Instrucciones**:
1. Implementar `eliminarDuplicados(ListaEnlazada<T> lista)`
2. Usar HashSet para rastrear elementos vistos
3. Mantener el orden original

```java
public static <T> void eliminarDuplicados(ListaEnlazada<T> lista) {
    HashSet<T> vistos = new HashSet<>();
    Nodo<T> actual = lista.getCabeza();
    Nodo<T> anterior = null;
    
    while (actual != null) {
        if (vistos.contains(actual.dato)) {
            anterior.siguiente = actual.siguiente;
        } else {
            vistos.add(actual.dato);
            anterior = actual;
        }
        actual = actual.siguiente;
    }
}
```

---

## Nivel Avanzado

### Ejercicio 5: Evaluación de Expresiones Postfijas
**Objetivo**: Evaluar expresiones en notación postfija.

**Instrucciones**:
1. Implementar `evaluarPostfija(String expresion)`
2. Usar pila para operandos
3. Soportar operadores: +, -, *, /

```java
public static int evaluarPostfija(String expresion) {
    Pila<Integer> pila = new Pila<>();
    String[] tokens = expresion.split(" ");
    
    for (String token : tokens) {
        if (esNumero(token)) {
            pila.push(Integer.parseInt(token));
        } else {
            int b = pila.pop();
            int a = pila.pop();
            pila.push(aplicarOperador(token, a, b));
        }
    }
    
    return pila.pop();
}

private static int aplicarOperador(String op, int a, int b) {
    switch (op) {
        case "+": return a + b;
        case "-": return a - b;
        case "*": return a * b;
        case "/": return a / b;
        default: throw new IllegalArgumentException("Operador inválido: " + op);
    }
}
```

**Casos de prueba**:
- `"3 4 +"` → 7
- `"5 3 - 2 *"` → 4
- `"6 2 / 3 +"` → 6

---

### Ejercicio 6: Merge de Listas Ordenadas
**Objetivo**: Fusión de dos listas enlazadas ordenadas.

**Instrucciones**:
1. Implementar `mergeOrdenado(ListaEnlazada<T> l1, ListaEnlazada<T> l2)`
2. Retornar una nueva lista ordenada
3. No crear nuevos nodos, reutilizar los existentes

---

## Ejercicios Teóricos

### Ejercicio 7: Comparación de Estructuras
**Preguntas**:
1. ¿Cuándo usar pila vs. cola?
2. ¿Qué ventaja tiene la cola circular sobre la lineal?
3. ¿Cuándo preferir lista enlazada sobre arreglo?

---

### Ejercicio 8: Análisis de Complejidad
**Instrucciones**: Analizar la complejidad de cada operación en:
- Pila con arreglo
- Cola circular
- Lista enlazada simple
- Lista doblemente enlazada

---

## Soluciones

> [!tip] Verificación
> Para cada ejercicio:
> 1. ¿La estructura correcta fue elegida?
> 2. ¿Los casos borde están manejados?
> 3. ¿Los resultados son correctos?
> 4. ¿La complejidad es la esperada?

---

## Referencias

- Goodrich, M. T., et al. (2013). *Data Structures and Algorithms in Java*.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*.

---
