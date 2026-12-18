---
title: "Tablas Hash"
date: 2026-03-24
type: tema-adicional
status: active
subject: "Estructuras de Datos y Algoritmos"
tags:
  - tema-adicional
  - hash
  - tabla-hash
  - diccionario
  - mapeo
  - EDA
aliases:
  - "Hash Table"
  - "HashMap"
---

# Tablas Hash

> [!abstract] Sinopsis
> Las tablas hash son estructuras de datos que mapean claves a valores usando una función hash, permitiendo acceso promedio O(1). Se estudian colisiones, funciones hash y diferentes estrategias de resolución.

---

## Objetivos de Aprendizaje

- Comprender el funcionamiento de una tabla hash.
- Implementar una tabla hash con encadenamiento (chaining).
- Entender las estrategias de resolución de colisiones.
- Analizar el factor de carga y su impacto.

---

## Diagrama de Tabla Hash

```mermaid
graph LR
    A[Clave] -->|hash function| B[Índice]
    B --> C[Slot 0]
    B --> D[Slot 1]
    B --> E[Slot 2]
    B --> F[Slot 3]
    
    C --> G[K1:V1]
    D --> H[K2:V2]
    E --> I[K3:V3]
    E --> J[K4:V4]
    F --> K[null]
    
    style A fill:#e74c3c
    style B fill:#f39c12
```

---

## Código de Ejemplo: Tabla Hash con Encadenamiento

```java
public class TablaHash<K, V> {
    
    private static class Nodo<K, V> {
        K clave;
        V valor;
        Nodo<K, V> siguiente;
        
        Nodo(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
        }
    }
    
    private Nodo<K, V>[] tabla;
    private int tamanio;
    private int capacidad;
    private static final int CAPACIDAD_DEFAULT = 16;
    private static final double FACTOR_CARGA_MAX = 0.75;
    
    @SuppressWarnings("unchecked")
    public TablaHash() {
        this.capacidad = CAPACIDAD_DEFAULT;
        this.tabla = new Nodo[capacidad];
        this.tamanio = 0;
    }
    
    /**
     * Función hash: convierte clave a índice.
     * Temporal: O(1)
     */
    private int hash(K clave) {
        return Math.abs(clave.hashCode()) % capacidad;
    }
    
    /**
     * Inserta o actualiza un par clave-valor.
     * Temporal: O(1) promedio, O(n) peor caso
     */
    public void put(K clave, V valor) {
        if (tamanio >= capacidad * FACTOR_CARGA_MAX) {
            redimensionar();
        }
        
        int indice = hash(clave);
        Nodo<K, V> actual = tabla[indice];
        
        // Buscar si la clave ya existe
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                actual.valor = valor; // Actualizar
                return;
            }
            actual = actual.siguiente;
        }
        
        // Insertar al inicio de la lista
        Nodo<K, V> nuevo = new Nodo<>(clave, valor);
        nuevo.siguiente = tabla[indice];
        tabla[indice] = nuevo;
        tamanio++;
    }
    
    /**
     * Obtiene el valor asociado a una clave.
     * Temporal: O(1) promedio, O(n) peor caso
     */
    public V get(K clave) {
        int indice = hash(clave);
        Nodo<K, V> actual = tabla[indice];
        
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                return actual.valor;
            }
            actual = actual.siguiente;
        }
        
        return null; // No encontrado
    }
    
    /**
     * Elimina un par clave-valor.
     * Temporal: O(1) promedio, O(n) peor caso
     */
    public V remove(K clave) {
        int indice = hash(clave);
        Nodo<K, V> actual = tabla[indice];
        Nodo<K, V> anterior = null;
        
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                if (anterior == null) {
                    tabla[indice] = actual.siguiente;
                } else {
                    anterior.siguiente = actual.siguiente;
                }
                tamanio--;
                return actual.valor;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        
        return null;
    }
    
    /**
     * Verifica si contiene una clave.
     * Temporal: O(1) promedio
     */
    public boolean containsKey(K clave) {
        return get(clave) != null;
    }
    
    public boolean isEmpty() {
        return tamanio == 0;
    }
    
    public int size() {
        return tamanio;
    }
    
    @SuppressWarnings("unchecked")
    private void redimensionar() {
        Nodo<K, V>[] tablaAnterior = tabla;
        capacidad *= 2;
        tabla = new Nodo[capacidad];
        tamanio = 0;
        
        for (Nodo<K, V> cabeza : tablaAnterior) {
            Nodo<K, V> actual = cabeza;
            while (actual != null) {
                put(actual.clave, actual.valor);
                actual = actual.siguiente;
            }
        }
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        boolean primero = true;
        for (Nodo<K, V> cabeza : tabla) {
            Nodo<K, V> actual = cabeza;
            while (actual != null) {
                if (!primero) sb.append(", ");
                sb.append(actual.clave).append("=").append(actual.valor);
                primero = false;
                actual = actual.siguiente;
            }
        }
        sb.append("}");
        return sb.toString();
    }
    
    public static void main(String[] args) {
        TablaHash<String, Integer> edades = new TablaHash<>();
        
        edades.put("Juan", 25);
        edades.put("María", 23);
        edades.put("Pedro", 28);
        edades.put("Ana", 22);
        
        System.out.println("Tabla: " + edades);
        System.out.println("Edad de Juan: " + edades.get("Juan"));
        System.out.println("¿Contiene María? " + edades.containsKey("María"));
        
        edades.remove("Pedro");
        System.out.println("Después de eliminar Pedro: " + edades);
    }
}
```

---

## Estrategias de Resolución de Colisiones

| Estrategia | Descripción | Ventaja | Desventaja |
|------------|-------------|---------|------------|
| **Encadenamiento** | Lista enlazada en cada slot | Simple, flexible | Consumo de memoria adicional |
| **Direccionamiento abierto** | Buscar siguiente slot libre | Sin punteros | clustering, factor carga ≤ 1 |
| **Doble hash** | Segunda función hash | Mejor distribución | Complejidad adicional |

---

## Complejidad

| Operación | Promedio | Peor Caso |
|-----------|----------|-----------|
| `put` | O(1) | O(n) |
| `get` | O(1) | O(n) |
| `remove` | O(1) | O(n) |
| `containsKey` | O(1) | O(n) |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **Mal hash**: Funciones hash que agrupan elementos causan colisiones frecuentes.
> 2. **Factor de carga alto**: Si > 0.75, el rendimiento degrada significativamente.
> 3. **No redimensionar**: Tabla demasiado pequeña causa O(n) en operaciones.
> 4. **Claves mutables**: Si la clave cambia después de insertarla, no se puede encontrar.

---

## Ejercicios Propuestos

1. **Implementación**: Crear una tabla hash completa con encadenamiento.
2. **Análisis**: Comparar rendimiento con diferentes funciones hash.
3. **Direccionamiento abierto**: Implementar tabla hash con probing lineal.
4. **Conteo de frecuencias**: Usar tabla hash para contar frecuencia de caracteres en un string.

---

## Sección nueva: Funciones Hash Comunes

> [!info] Tipos de funciones hash
> 1. **División**: hash(k) = k % m
> 2. **Multiplicación**: hash(k) = floor(m * (k * A % 1))
> 3. **Universal hashing**: hash(k) = ((ak + b) % p) % m
> 4. **Para strings**: hash(s) = Σ s[i] * 31^(n-1-i)

---

## Sección nueva: Factor de Carga

> [!warning] Factor de carga (λ)
> λ = n / m (elementos / slots)
> - Si λ < 0.5: buena distribución
> - Si λ > 0.75: muchas colisiones, redimensionar
> - Java HashMap usa λ_max = 0.75

---

## Trace de Inserción con Hash

> [!example] Inserción con hash(key) = key % 4
> | Clave | Hash | Slot | Acción |
> |-------|------|------|--------|
> | "Juan" | 2 | 2 | Insertar en lista del slot 2 |
> | "María" | 1 | 1 | Insertar en lista del slot 1 |
> | "Pedro" | 0 | 0 | Insertar en lista del slot 0 |
> | "Ana" | 2 | 2 | Colisión! Agregar a lista del slot 2 |

```mermaid
graph LR
    subgraph "Tabla Hash con Encadenamiento"
        S0[Slot 0] --> N1[Pedro:V3]
        S1[Slot 1] --> N2[María:V2]
        S2[Slot 2] --> N3[Juan:V1]
        S2 --> N4[Ana:V4]
        S3[Slot 3] --> NULL[null]
    end
```

---

## Referencias

- Sznajdleder, P. A. (2012). *Algoritmos a fondo*, Cap. 15.3.
- Cormen, T. H., et al. (2009). *Introduction to Algorithms*, Cap. 11.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 3.
- Java HashMap: https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html

---
