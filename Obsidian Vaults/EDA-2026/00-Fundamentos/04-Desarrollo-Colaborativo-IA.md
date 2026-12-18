---
title: "Clase 4: Desarrollo Colaborativo Asistido por Agentes de IA"
date: 2026-03-24
type: clase
status: active
clase: 4
parte: "I - Fundamentos"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - fundamentos
  - IA
  - copilot
  - desarrollo-colaborativo
  - EDA
aliases:
  - "IA en Desarrollo"
  - "Copilot EDA"
---

# Clase 4: Desarrollo Colaborativo Asistido por Agentes de IA

> [!abstract] Sinopsis
> Se explora cómo los agentes de IA (GitHub Copilot, ChatGPT, Claude) pueden asistir en el proceso de desarrollo de software, con énfasis en buenas prácticas, limitaciones éticas y uso responsable en el contexto académico.

---

## Objetivos de Aprendizaje

- Conocer las herramientas de IA disponibles para desarrollo de software.
- Entender las capacidades y limitaciones de los asistentes de IA.
- Aplicar buenas prácticas al usar IA como herramienta de desarrollo.
- Distinguir entre asistencia y plagio en el contexto académico.

---

## Herramientas de IA para Desarrollo

| Herramienta | Tipo | Integración | Uso Principal |
|-------------|------|-------------|---------------|
| GitHub Copilot | Autocompletado | VS Code, JetBrains | Sugerencias de código en tiempo real |
| ChatGPT | Conversacional | Web, API | Explicaciones, debugging, diseño |
| Claude | Conversacional | Web, API | Análisis profundo, documentación |
| Cursor | IDE integrado | Standalone | Edición asistida por IA |

---

## Buenas Prácticas con IA

> [!tip] Regla de oro
> **La IA es un asistente, no un reemplazo del pensamiento.**

1. **Entendé antes de copiar**: No uses código que no comprendas.
2. **Validá siempre**: La IA puede generar código incorrecto o ineficiente.
3. **Documentá**: Anotá por qué elegiste cierta implementación.
4. **Testeá**: La IA no garantiza que el código funcione correctamente.
5. **Respetá la integridad académica**: Usá IA para aprender, no para evadir el trabajo.

---

## Código de Ejemplo: Prompt Efectivo vs Inefectivo

```java
// ❌ Prompt inefectivo: "Haceme una pila"
// Esto genera código genérico sin contexto

// ✅ Prompt efectivo: "Implementá una Pila genérica en Java usando 
//    arreglos, con métodos push, pop, peek, isEmpty y扩容 automática.
//    Incluí manejo de excepciones para pila vacíqa."

public class Pila<T> {
    private T[] elementos;
    private int tope;
    private static final int CAPACIDAD_INICIAL = 10;

    @SuppressWarnings("unchecked")
    public Pila() {
        this.elementos = (T[]) new Object[CAPACIDAD_INICIAL];
        this.tope = 0;
    }

    public void push(T elemento) {
        if (tope == elementos.length) {
            expandir();
        }
        elementos[tope++] = elemento;
    }

    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        T elemento = elementos[--tope];
        elementos[tope] = null; // Ayuda al GC
        return elemento;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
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

## Complejidad

| Operación | Temporal | Espacial |
|-----------|----------|----------|
| `push` | O(1) amortizado | O(n) |
| `pop` | O(1) | O(1) |
| `peek` | O(1) | O(1) |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **Copiar código sin entenderlo**: La IA genera código plausible pero no siempre correcto.
> 2. **No validar lógica**: La IA puede confundir índices, condiciones de borde, etc.
> 3. **Dependencia excesiva**: Perdés la capacidad de resolver problemas por tu cuenta.
> 4. **Plagio académico**: Usar IA para generar trabajo que presentás como propio sin comprensión.

---

## Ejercicios Propuestos

1. **Análisis de código generado**: Pedile a una IA que implemente una Cola con arreglos circulares. Analizá si la implementación es correcta.
2. **Refactorización**: Tomá un código generado y mejorá su legibilidad, documentación y manejo de errores.
3. **Debugging**: Presentá a la IA un código con bugs intencionales y evaluá si los detecta.
4. **Comparación**: Implementá un algoritmo de búsqueda binaria sin IA y luego con asistencia de IA. Compará los resultados.

---

## Referencias

- GitHub Copilot Documentation: https://docs.github.com/copilot
- OpenAI Best Practices: https://platform.openai.com/docs/guides/gpt-best-practices
- ACM Code of Ethics: https://www.acm.org/code-of-ethics

---
