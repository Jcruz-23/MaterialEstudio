---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/2
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Espacio Muestral"
  - "Eventos"
---

# Espacio Muestral y Eventos

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=35|Walpole p.35-40]] — Sección 2.1: Espacio muestral
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=38|Walpole p.40-46]] — Sección 2.2: Eventos
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: IUAPYE_U2-Probabilidades.pdf

---

## Experimento Aleatorio

> [!info] Experimento Aleatorio
> Proceso que cumple:
> 1. Tiene dos o más resultados posibles, conocidos
> 2. No se puede predecir el resultado
> 3. Es posible repetirlo en iguales condiciones


**¿Por qué importa?** Sin estas tres condiciones no se puede aplicar probabilidad. Si el resultado es predecible, no hay azar. Si no se puede repetir, no se pueden estimar frecuencias.

### Ejemplos y No-Ejemplos

| Situación | ¿Es aleatorio? | Razón |
|-----------|----------------|-------|
| Lanzar un dado | ✓ Sí | 6 resultados, no predecible, repetible |
| Lanzar una moneda | ✓ Sí | 2 resultados, no predecible, repetible |
| Medir la temperatura a las 12:00 | ✓ Sí | Resultado numérico, varía cada vez |
| Sacar una bola de una urna | ✓ Sí | Resultados posibles, no predecible |
| Sumar 2+2 | ✗ No | Resultado siempre es 4 (predecible) |
| Que llueva el 15/10/2030 | ✗ No | No se puede repetir en iguales condiciones |

---

## Espacio Muestral (Ω)

> [!info] Espacio Muestral
> Conjunto de **todos** los resultados posibles de un experimento aleatorio. Se denota con **Ω** (omega).
> Es **exhaustivo** (incluye todos los resultados) y **mutuamente excluyente** (un resultado no puede ser dos cosas a la vez).

### ¿Cómo definir Ω correctamente?

**Paso a paso:**
1. Identificar qué se está observando del experimento
2. Listar **todos** los resultados posibles
3. Verificar que no falte ninguno y que no se repitan

### Ejemplos

| Experimento | Ω | Tamaño de Ω |
|-------------|---|-------------|
| Lanzar moneda | {Cara, Cruz} | 2 |
| Lanzar dado | {1, 2, 3, 4, 5, 6} | 6 |
| Dos dados (orden importa) | {(1,1), (1,2), ..., (6,6)} | 36 |
| Lanzar moneda 3 veces | {CCC, CCCr, CCrC, CCrr, CrCC, CrCr, CrrC, Crrr, rCCC, rCCr, rCrC, rCrr, rrCC, rrCr, rrrC, rrrr} | 16 |
| Tiempo de espera (continuo) | [0, ∞) | Infinito |
| Color favorito | {rojo, azul, verde, amarillo} | 4 |

> [!warning] Error común
> Olvidar resultados. Ejemplo: al lanzar dos dados, muchos escriben solo las sumas {2,3,...,12}, pero Ω son los **pares ordenados** (36 elementos), no las sumas (11 elementos).

---

## Eventos

> [!info] Evento
> Subconjunto del espacio muestral Ω. Es un conjunto de resultados favorables.
> Un evento **ocurre** si el resultado del experimento pertenece al conjunto.

### Tipos de Eventos

| Tipo | Definición | Notación | Ejemplo (dado) |
|------|------------|----------|----------------|
| **Simple** | Un solo resultado | {3} | Salir un 3 |
| **Compuesto** | Varios resultados | {1, 3, 5} | Salir impar |
| **Imposible** | Nunca ocurre | ∅ | Salir un 7 |
| **Seguro/Certo** | Siempre ocurre | Ω | Salir un número entre 1 y 6 |

### ¿Por qué importa la diferencia?

- Un **evento simple** tiene una sola forma de ocurrir
- Un **evento compuesto** tiene varias formas: P({1,3,5}) = P({1}) + P({3}) + P({5})
- El **evento imposible** tiene P(∅) = 0
- El **evento seguro** tiene P(Ω) = 1

---

## Operaciones con Eventos

### Unión (A ∪ B)
> A ocurre **o** B ocurre **o** ambos. Se lee "A unión B".

**Ejemplo:** Lanzar un dado. A = {salir par} = {2,4,6}, B = {salir mayor a 4} = {5,6}.
A ∪ B = {2,4,5,6} → P(A∪B) = 4/6 = 2/3

```
    ┌─────────┐
    │  A   ┌──┼──┐
    │      │////│  │
    │      │A∪B│  │
    └──────┼──┘  │
           │  B  │
           └─────┘
```

### Intersección (A ∩ B)
> A **y** B ocurren ambos. Se lee "A intersección B".

**Ejemplo:** A = {salir par} = {2,4,6}, B = {salir mayor a 4} = {5,6}.
A ∩ B = {6} → P(A∩B) = 1/6

```
    ┌─────────┐
    │  A   ┌──┼──┐
    │      │██│  │
    │      │A∩B│  │
    └──────┼──┘  │
           │  B  │
           └─────┘
```

### Complemento (A')
> A **no** ocurre. Se lee "complemento de A" o "no A".

**Propiedad clave:** P(A') = 1 - P(A)

**Ejemplo:** A = {salir 3}, entonces A' = {1,2,4,5,6}. P(A') = 5/6 = 1 - 1/6.

### Diferencia (A - B)
> A ocurre pero B no. Equivale a A ∩ B'.

**Ejemplo:** A = {1,2,3,4,5,6}, B = {4,5,6,7}. A - B = {1,2,3}.

---

## Eventos Mutuamente Excluyentes

> [!info] Exclusión Mutua
> Dos eventos A y B son mutuamente excluyentes si:
> $$A \cap B = \emptyset$$
> No pueden ocurrir simultáneamente.

**Ejemplo:** Al lanzar un dado, {1} y {2} son mutuamente excluyentes (no pueden salir ambos a la vez).

**Ejemplo NO excluyente:** {1,2,3} y {3,4,5} **no** son excluyentes porque comparten el 3.

> [!tip] Regla práctica
> Si dos eventos tienen al menos un resultado en común, **no** son mutuamente excluyentes.

---

## Ejemplo Resuelto

> [!example] Situación Ejemplo 1
> Dos vendedores M1 (40%) y M2 (60%).
> - 5% de M1 son pagados en efectivo
> - 2% de M2 son pagados en efectivo
>
> **Pregunta:** ¿Probabilidad de que una venta sea en efectivo?

**Solución:**
1. Identificar eventos: M1 = venta de M1, M2 = venta de M2, E = efectivo
2. Datos: P(M1) = 0.40, P(M2) = 0.60
3. Condiciones: P(E|M1) = 0.05, P(E|M2) = 0.02
4. Aplicar probabilidad total:
   - P(E) = P(M1)·P(E|M1) + P(M2)·P(E|M2)
   - P(E) = 0.40·0.05 + 0.60·0.02 = 0.020 + 0.012 = **0.032** (3.2%)

> [!note] ¿Qué significa?
> El 3.2% de todas las ventas se pagan en efectivo, considerando la proporción de ventas de cada vendedor y su tasa particular de pagos en efectivo.

---

## Ejemplo Resuelto 2

> [!example] Lanzar dos dados
> Definir Ω y los siguientes eventos:
> A = {suma > 9}, B = {primer dado = 6}, C = {ambos dados iguales}
>
> **Solución:**
>
> Ω = todos los pares (i,j) con i,j ∈ {1,...,6} → |Ω| = 36
>
> - A = {(4,6), (5,5), (5,6), (6,4), (6,5), (6,6)} → |A| = 6 → P(A) = 6/36 = 1/6
> - B = {(6,1), (6,2), (6,3), (6,4), (6,5), (6,6)} → |B| = 6 → P(B) = 6/36 = 1/6
> - C = {(1,1), (2,2), (3,3), (4,4), (5,5), (6,6)} → |C| = 6 → P(C) = 6/36 = 1/6
>
> **Intersecciones:**
> - A ∩ B = {(6,4), (6,5), (6,6)} → P(A∩B) = 3/36 = 1/12
> - A ∩ C = {(5,5), (6,6)} → P(A∩C) = 2/36 = 1/18
> - B ∩ C = {(6,6)} → P(B∩C) = 1/36

---

## Resumen Visual

```mermaid
graph TD
    AE["Experimento Aleatorio"] --> EM["Espacio Muestral Ω"]
    EM --> EVT["Eventos (subconjuntos)"]
    EVT --> ESimple["Simple: {3}"]
    EVT --> ECompuesto["Compuesto: {1,3,5}"]
    EVT --> EImp["Imposible: ∅"]
    EVT --> ESeg["Seguro: Ω"]
    EVT --> OP["Operaciones"]
    OP --> Union["Unión A∪B"]
    OP --> Inter["Intersección A∩B"]
    OP --> Compl["Complemento A'"]
```

---

## Enlaces Relacionados

- [[02-Probabilidad-y-Variables-Aleatorias/02-Probabilidad]] - Definición de probabilidad
- [[02-Probabilidad-y-Variables-Aleatorias/03-Tecnicas-de-Conteo]] - Técnicas de conteo
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC