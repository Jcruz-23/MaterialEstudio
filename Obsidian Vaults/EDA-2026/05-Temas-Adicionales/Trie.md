---
title: "Trie (Árbol de Prefijos)"
date: 2026-03-24
type: tema-adicional
status: active
subject: "Estructuras de Datos y Algoritmos"
tags:
  - tema-adicional
  - trie
  - prefijos
  - autocomplete
  - diccionario
  - EDA
aliases:
  - "Prefix Tree"
  - "Árbol de Prefijos"
---

# Trie (Árbol de Prefijos)

> [!abstract] Sinopsis
> El Trie es una estructura de datos en árbol para almacenar cadenas de caracteres de forma eficiente. Permite búsquedas por prefijo en O(m) donde m es la longitud del prefijo, ideal para autocompletado y diccionarios.

---

## Objetivos de Aprendizaje

- Comprender la estructura del Trie y sus nodos.
- Implementar inserción, búsqueda y eliminación de cadenas.
- Implementar búsqueda por prefijo.
- Aplicar Tries en problemas de autocompletado.

---

## Estructura del Trie

```mermaid
graph TD
    A[raíz] --> B[a]
    A --> C[b]
    A --> D[c]
    B --> E[p]
    B --> F[r]
    E --> G[p:.fin]
    E --> H[l:fin]
    F --> I[e:fin]
    C --> J[a:fin]
    C --> K[o]
    K --> L[t:fin]
    
    style G fill:#2ecc71
    style H fill:#2ecc71
    style I fill:#2ecc71
    style J fill:#2ecc71
    style L fill:#2ecc71
```

---

## Código de Ejemplo: Trie Completo

```java
public class Trie {
    
    private static class NodoTrie {
        NodoTrie[] hijos;
        boolean esFinPalabra;
        
        NodoTrie() {
            hijos = new NodoTrie[26]; // Solo minúsculas a-z
            esFinPalabra = false;
        }
    }
    
    private NodoTrie raiz;
    
    public Trie() {
        raiz = new NodoTrie();
    }
    
    /**
     * Inserta una palabra en el Trie.
     * Temporal: O(m) donde m = longitud de la palabra
     */
    public void insertar(String palabra) {
        NodoTrie actual = raiz;
        
        for (char c : palabra.toCharArray()) {
            int indice = c - 'a';
            if (actual.hijos[indice] == null) {
                actual.hijos[indice] = new NodoTrie();
            }
            actual = actual.hijos[indice];
        }
        
        actual.esFinPalabra = true;
    }
    
    /**
     * Busca una palabra completa en el Trie.
     * Temporal: O(m)
     */
    public boolean buscar(String palabra) {
        NodoTrie nodo = buscarNodo(palabra);
        return nodo != null && nodo.esFinPalabra;
    }
    
    /**
     * Verifica si existe alguna palabra con el prefijo dado.
     * Temporal: O(m)
     */
    public boolean empiezaCon(String prefijo) {
        return buscarNodo(prefijo) != null;
    }
    
    private NodoTrie buscarNodo(String prefijo) {
        NodoTrie actual = raiz;
        
        for (char c : prefijo.toCharArray()) {
            int indice = c - 'a';
            if (actual.hijos[indice] == null) {
                return null;
            }
            actual = actual.hijos[indice];
        }
        
        return actual;
    }
    
    private boolean esHijosVacios(NodoTrie nodo) {
        for (NodoTrie hijo : nodo.hijos) {
            if (hijo != null) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Elimina una palabra del Trie.
     * Temporal: O(m)
     */
    public void eliminar(String palabra) {
        eliminarRecursivo(raiz, palabra, 0);
    }
    
    private boolean eliminarRecursivo(NodoTrie actual, String palabra, int indice) {
        if (indice == palabra.length()) {
            if (!actual.esFinPalabra) {
                return false; // La palabra no existe
            }
            actual.esFinPalabra = false;
            return !esHijosVacios(actual);
        }
        
        int charIndice = palabra.charAt(indice) - 'a';
        NodoTrie hijo = actual.hijos[charIndice];
        
        if (hijo == null) {
            return false; // La palabra no existe
        }
        
        boolean debeEliminarHijo = eliminarRecursivo(hijo, palabra, indice + 1);
        
        if (debeEliminarHijo) {
            actual.hijos[charIndice] = null;
            return !actual.esFinPalabra && !esHijosVacios(actual);
        }
        
        return false;
    }
    
    /**
     * Retorna todas las palabras que comienzan con el prefijo dado.
     * Temporal: O(p + n) donde p = prefijo, n = número de resultados
     */
    public List<String> buscarPalabras(String prefijo) {
        List<String> resultado = new ArrayList<>();
        NodoTrie nodo = buscarNodo(prefijo);
        
        if (nodo != null) {
            buscarPalabrasRecursivo(nodo, prefijo, resultado);
        }
        
        return resultado;
    }
    
    private void buscarPalabrasRecursivo(NodoTrie nodo, String prefijo, List<String> resultado) {
        if (nodo.esFinPalabra) {
            resultado.add(prefijo);
        }
        
        for (int i = 0; i < 26; i++) {
            if (nodo.hijos[i] != null) {
                char c = (char) ('a' + i);
                buscarPalabrasRecursivo(nodo.hijos[i], prefijo + c, resultado);
            }
        }
    }
    
    /**
     * Retorna el número de palabras almacenadas.
     * Temporal: O(n)
     */
    public int contarPalabras() {
        return contarPalabrasRecursivo(raiz);
    }
    
    private int contarPalabrasRecursivo(NodoTrie nodo) {
        int count = 0;
        if (nodo.esFinPalabra) count++;
        
        for (NodoTrie hijo : nodo.hijos) {
            if (hijo != null) {
                count += contarPalabrasRecursivo(hijo);
            }
        }
        
        return count;
    }
    
    public static void main(String[] args) {
        Trie trie = new Trie();
        
        // Insertar palabras
        trie.insertar("apple");
        trie.insertar("app");
        trie.insertar("application");
        trie.insertar("banana");
        trie.insertar("band");
        trie.insertar("bandana");
        
        // Búsquedas
        System.out.println("¿Contiene 'apple'? " + trie.buscar("apple"));
        System.out.println("¿Contiene 'app'? " + trie.buscar("app"));
        System.out.println("¿Empieza con 'ban'? " + trie.empiezaCon("ban"));
        
        // Autocompletado
        System.out.println("\nPalabras con prefijo 'app':");
        trie.buscarPalabras("app").forEach(System.out::println);
        
        System.out.println("\nPalabras con prefijo 'ban':");
        trie.buscarPalabras("ban").forEach(System.out::println);
        
        // Conteo
        System.out.println("\nTotal de palabras: " + trie.contarPalabras());
        
        // Eliminación
        trie.eliminar("app");
        System.out.println("\n¿Contiene 'app' después de eliminar? " + trie.buscar("app"));
        System.out.println("¿Contiene 'apple' después de eliminar 'app'? " + trie.buscar("apple"));
    }
}
```

---

## Operaciones y Complejidad

| Operación | Temporal | Espacial |
|-----------|----------|----------|
| `insertar` | O(m) | O(m) |
| `buscar` | O(m) | O(1) |
| `empiezaCon` | O(m) | O(1) |
| `eliminar` | O(m) | O(m) |
| `buscarPalabras` | O(p + n) | O(n) |

> donde m = longitud de la palabra, p = longitud del prefijo, n = número de resultados

---

## Aplicaciones

> [!tip] Usos comunes
> 1. **Autocompletado**: Sugerencias de búsqueda en tiempo real.
> 2. **Corrector ortográfico**: Verificar si una palabra existe.
> 3. **Diccionario**: Almacenamiento eficiente de palabras.
> 4. **Procesamiento de texto**: Análisis de frecuencia de palabras.
> 5. **Rutamiento IP**: Tablas de enrutamiento por prefijo.
> 6. **Juegos**: Búsqueda de palabras en Scrabble.

---

## Sección nueva: Autocompletado

```java
public List<String> autocompletado(String prefijo) {
    List<String> resultado = new ArrayList<>();
    NodoTrie nodo = buscarNodo(prefijo);
    if (nodo != null) {
        collectWords(nodo, prefijo, resultado);
    }
    return resultado;
}

private void collectWords(NodoTrie nodo, String prefijo, List<String> resultado) {
    if (nodo.esFinPalabra) {
        resultado.add(prefijo);
    }
    for (int i = 0; i < 26; i++) {
        if (nodo.hijos[i] != null) {
            collectWords(nodo.hijos[i], prefijo + (char)('a' + i), resultado);
        }
    }
}
```

---

## Trace de Búsqueda por Prefijo

> [!example] Buscar prefijo "app"
> 1. Empezar en raíz
> 2. Buscar hijo 'a' → encontrado
> 3. Buscar hijo 'p' → encontrado
> 4. Buscar hijo 'p' → encontrado
> 5. Nodo tiene esFinPalabra = true → "app" existe
> 6. Nodo tiene hijos → buscar más
> 7. Hijo 'l' → encontrado, hijo 'e' → encontrado → "apple" existe

---

## Ejercicios Propuestos

1. **Implementación completa**: Crear un Trie con todas las operaciones.
2. **Autocompletado**: Implementar un sistema de autocompletado.
3. **Conteo de prefijos**: Contar cuántas palabras tienen un prefijo específico.
4. **Longest Common Prefix**: Encontrar el prefijo común más largo de un conjunto de palabras.

---

## Referencias

- Sznajdleder, P. A. (2012). *Algoritmos a fondo*.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 5.
- Goodrich, M. T., et al. (2013). *Data Structures and Algorithms in Java*, Cap. 13.
- Wikipedia: Trie — https://en.wikipedia.org/wiki/Trie

---