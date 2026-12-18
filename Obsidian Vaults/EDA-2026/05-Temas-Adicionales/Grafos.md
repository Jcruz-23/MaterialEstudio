---
title: "Grafos"
date: 2026-03-24
type: tema-adicional
status: active
subject: "Estructuras de Datos y Algoritmos"
tags:
  - tema-adicional
  - grafos
  - graph
  - BFS
  - DFS
  - Dijkstra
  - EDA
aliases:
  - "Graph"
  - "Teoría de Grafos"
---

# Grafos

> [!abstract] Sinopsis
> Los grafos son estructuras que representan relaciones entre pares de objetos. Se estudian representaciones (matriz de adyacencia, lista de adyacencia), recorridos (BFS, DFS) y algoritmos de caminos mínimos (Dijkstra).

---

## Objetivos de Aprendizaje

- Comprender la terminología de grafos (vértices, aristas, dirigido, no dirigido).
- Implementar grafos con matriz y lista de adyacencia.
- Implementar BFS y DFS para grafos.
- Implementar el algoritmo de Dijkstra para caminos mínimos.

---

## Terminología

| Término | Definición |
|---------|------------|
| **Vértice (nodo)** | Elemento del grafo |
| **Arista (borde)** | Conexión entre vértices |
| **Grafo dirigido** | Aristas con dirección |
| **Grafo no dirigido** | Aristas sin dirección |
| **Grado** | Número de aristas de un vértice |
| **Camino** | Secuencia de vértices conectados |
| **Ciclo** | Camino que empieza y termina en el mismo vértice |

---

## Diagrama de Grafo

```mermaid
graph LR
    A --- B
    A --- C
    B --- D
    C --- D
    D --- E
    
    style A fill:#e74c3c
    style B fill:#3498db
    style C fill:#3498db
    style D fill:#2ecc71
    style E fill:#f39c12
```

---

## Código de Ejemplo: Grafo con Lista de Adyacencia

```java
import java.util.*;

public class Grafo<T> {
    
    private Map<T, List<T>> adyacencia;
    private boolean dirigido;
    
    public Grafo(boolean dirigido) {
        this.adyacencia = new HashMap<>();
        this.dirigido = dirigido;
    }
    
    /**
     * Agrega un vértice al grafo.
     */
    public void agregarVertice(T vertice) {
        adyacencia.putIfAbsent(vertice, new ArrayList<>());
    }
    
    /**
     * Agrega una arista entre dos vértices.
     */
    public void agregarArista(T origen, T destino) {
        agregarVertice(origen);
        agregarVertice(destino);
        
        adyacencia.get(origen).add(destino);
        if (!dirigido) {
            adyacencia.get(destino).add(origen);
        }
    }
    
    /**
     * BFS - Búsqueda en Amplitud.
     * Temporal: O(V + E)
     */
    public List<T> bfs(T inicio) {
        List<T> visitado = new ArrayList<>();
        Set<T> explorado = new HashSet<>();
        Queue<T> cola = new LinkedList<>();
        
        cola.offer(inicio);
        explorado.add(inicio);
        
        while (!cola.isEmpty()) {
            T actual = cola.poll();
            visitado.add(actual);
            
            for (T vecino : adyacencia.getOrDefault(actual, Collections.emptyList())) {
                if (!explorado.contains(vecino)) {
                    explorado.add(vecino);
                    cola.offer(vecino);
                }
            }
        }
        
        return visitado;
    }
    
    /**
     * DFS - Búsqueda en Profundidad.
     * Temporal: O(V + E)
     */
    public List<T> dfs(T inicio) {
        List<T> visitado = new ArrayList<>();
        Set<T> explorado = new HashSet<>();
        dfsRecursivo(inicio, visitado, explorado);
        return visitado;
    }
    
    private void dfsRecursivo(T actual, List<T> visitado, Set<T> explorado) {
        explorado.add(actual);
        visitado.add(actual);
        
        for (T vecino : adyacencia.getOrDefault(actual, Collections.emptyList())) {
            if (!explorado.contains(vecino)) {
                dfsRecursivo(vecino, visitado, explorado);
            }
        }
    }
    
    /**
     * Dijkstra - Camino más corto (ponderado).
     * Temporal: O((V + E) log V) con PriorityQueue
     */
    public Map<T, Integer> dijkstra(T inicio, Map<String, Integer> pesos) {
        Map<T, Integer> distancias = new HashMap<>();
        PriorityQueue<T> cola = new PriorityQueue<>(
            Comparator.comparingInt(distancias::get)
        );
        
        for (T vertice : adyacencia.keySet()) {
            distancias.put(vertice, Integer.MAX_VALUE);
        }
        distancias.put(inicio, 0);
        cola.offer(inicio);
        
        while (!cola.isEmpty()) {
            T actual = cola.poll();
            int distActual = distancias.get(actual);
            
            for (T vecino : adyacencia.getOrDefault(actual, Collections.emptyList())) {
                String clave = actual + "->" + vecino;
                int peso = pesos.getOrDefault(clave, 1);
                int nuevaDist = distActual + peso;
                
                if (nuevaDist < distancias.get(vecino)) {
                    distancias.put(vecino, nuevaDist);
                    cola.offer(vecino);
                }
            }
        }
        
        return distancias;
    }
    
    public boolean tieneCiclo() {
        Set<T> visitado = new HashSet<>();
        Set<T> enPila = new HashSet<>();
        
        for (T vertice : adyacencia.keySet()) {
            if (!visitado.contains(vertice)) {
                if (tieneCicloDFS(vertice, visitado, enPila)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean tieneCicloDFS(T actual, Set<T> visitado, Set<T> enPila) {
        visitado.add(actual);
        enPila.add(actual);
        
        for (T vecino : adyacencia.getOrDefault(actual, Collections.emptyList())) {
            if (enPila.contains(vecino)) return true;
            if (!visitado.contains(vecino) && tieneCicloDFS(vecino, visitado, enPila)) {
                return true;
            }
        }
        
        enPila.remove(actual);
        return false;
    }
    
    public void imprimir() {
        for (T vertice : adyacencia.keySet()) {
            System.out.print(vertice + " → ");
            System.out.println(adyacencia.get(vertice));
        }
    }
    
    public static void main(String[] args) {
        Grafo<String> grafo = new Grafo<>(false);
        
        grafo.agregarArista("A", "B");
        grafo.agregarArista("A", "C");
        grafo.agregarArista("B", "D");
        grafo.agregarArista("C", "D");
        grafo.agregarArista("D", "E");
        
        System.out.println("=== Grafo ===");
        grafo.imprimir();
        
        System.out.println("\n=== BFS desde A ===");
        System.out.println(grafo.bfs("A"));
        
        System.out.println("\n=== DFS desde A ===");
        System.out.println(grafo.dfs("A"));
        
        System.out.println("\n¿Tiene ciclo? " + grafo.tieneCiclo());
    }
}
```

---

## Complejidad

| Algoritmo | Temporal | Espacial |
|-----------|----------|----------|
| BFS | O(V + E) | O(V) |
| DFS | O(V + E) | O(V) |
| Dijkstra | O((V + E) log V) | O(V) |
| Detección ciclo | O(V + E) | O(V) |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **No marcar visitados**: En DFS/BFS, si no se marca un vértice como visitado, se entra en bucle infinito.
> 2. **Confundir dirigido con no dirigido**: Las aristas se agregan en una o dos direcciones.
> 3. **Pesos negativos en Dijkstra**: Dijkstra no funciona con aristas de peso negativo.
> 4. **Grafo desconectado**: BFS/DFS solo alcanzan componentes conectados al vértice inicial.

---

## Ejercicios Propuestos

1. **Implementación**: Crear un grafo completo con BFS y DFS.
2. **Ruta más corta**: Encontrar la ruta más corta entre dos vértices.
3. **Ordenamiento topológico**: Implementar topological sort para grafos dirigidos acíclicos.
4. **Componentes conectados**: Contar el número de componentes conectados.
5. **Detección de ciclos**: Verificar si un grafo dirigido tiene ciclos.

---

## Referencias

- Sznajdleder, P. A. (2012). *Algoritmos a fondo*, Cap. 22.
- Cormen, T. H., et al. (2009). *Introduction to Algorithms*, Cap. 22-24.
- Sedgewick, R., & Wayne, K. (2011). *Algorithms*, Cap. 4.
- Goodrich, M. T., et al. (2013). *Data Structures and Algorithms in Java*, Cap. 9.

---
