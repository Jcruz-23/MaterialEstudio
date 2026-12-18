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
  - "Definición de Probabilidad"
  - "Axiomas de Kolmogorov"
---

# Probabilidad

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=46|Walpole p.46-53]] — Sección 2.4: Probabilidad de un evento
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=56|Walpole p.53-58]] — Sección 2.5: Reglas aditivas
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Definiciones

### Enfoque Clásico
$$P(A) = \frac{\text{N° resultados favorables}}{\text{N° total resultados posibles}}$$

**¿Cuándo se usa?** Cuando todos los resultados son **equi-probables** (un dado justo, una moneda justa).

**Ejemplo:** P(salir 3 en dado) = 1/6

**Ejemplo 2:** ¿P(salir número par en dado)?
Favorables = {2, 4, 6} = 3 resultados
P(par) = 3/6 = **1/2**

### Enfoque Frecuencial
$$P(A) \approx \frac{\text{N° veces que ocurre A}}{\text{N° total de ensayos}}$$

**¿Cuándo se usa?** Cuando podemos repetir el experimento muchas veces y contar frecuencias.

**Ejemplo:** Si lanzo un dado 100 veces y sale el 3 veinte veces: P(3) ≈ 20/100 = 0.20

> [!note] Convergencia
> A mayor número de ensayos, más se aproxima la frecuencia relativa a la probabilidad real. Con 1000 ensayos en vez de 100, el valor sería más cercano a 1/6 ≈ 0.1667.

### Enfoque Subjetivo
Basado en juicio personal o experiencia. No se usa en Ingeniería, pero es válido en la vida cotidiana.

**Ejemplo:** "Creo que hay 70% de probabilidad de que llueva mañana" — basado en mi experiencia y la sensación del día.

---

## Axiomas de Kolmogorov

> [!info] Axiomas de Kolmogorov
> Son las tres reglas **fundamentales** que toda medida de probabilidad debe cumplir. De ellas se derivan todas las demás propiedades.
>
> 1. **No negatividad:** P(A) ≥ 0
>    - No existe probabilidad negativa. El 0 es lo menos probable, el 1 es lo más probable.
>
> 2. **Normalización:** P(Ω) = 1
>    - Algo **siempre** va a pasar. La suma de todas las posibilidades es 100%.
>
> 3. **Aditividad:** Si A ∩ B = ∅, entonces P(A ∪ B) = P(A) + P(B)
>    - Si dos eventos no pueden ocurrir juntos, la probabilidad de que ocurra "A o B" es la suma de sus probabilidades individuales.

**¿Por qué importan?** De estos tres axiomas se puede demostrar todo lo demás en probabilidad. Son los "ladrillos" fundamentales.

---

## Propiedades Derivadas

| Propiedad | Fórmula | ¿Por qué? |
|-----------|---------|------------|
| Complemento | P(A') = 1 - P(A) | Si A no pasa, pasa todo lo demás. De los axiomas. |
| Unión general | P(A ∪ B) = P(A) + P(B) - P(A ∩ B) | Se resta la intersección para no contar doble |
| Unión excluyente | P(A ∪ B) = P(A) + P(B) si A ∩ B = ∅ | Caso especial de la unión general |
| Imposible | P(∅) = 0 | Deriva de P(Ω) = 1 y P(A') = 1 - P(A) |
| Seguro | P(Ω) = 1 | Es el axioma de normalización |

### ¿Por qué se resta P(A ∩ B) en la unión general?

Porque cuando sumamos P(A) + P(B), los elementos que están en **ambos** se cuentan dos veces. La intersección los corrige.

**Ejemplo visual:** Si A tiene 10 elementos, B tiene 8, y comparten 3:
- P(A∪B) = P(A) + P(B) - P(A∩B) = 10 + 8 - 3 = 15 (no 18)

---

## Reglas Aditivas

### Regla Aditiva General
$$P(A \cup B) = P(A) + P(B) - P(A \cap B)$$

**¿Cuándo usarla?** Siempre, a menos que A y B sean mutuamente excluyentes.

### Regla para Mutuamente Excluyentes
Si A ∩ B = ∅:
$$P(A \cup B) = P(A) + P(B)$$

**¿Cuándo usarla?** Solo cuando A y B **no pueden ocurrir juntos**.

---

## Ejemplo Resuelto

> [!example] Dos Dados
> Lanzar dos dados. ¿P(suma = 7)?
>
> **Espacio muestral:** 36 resultados
> **Favorables:** (1,6), (2,5), (3,4), (4,3), (5,2), (6,1) = 6
>
> P(suma = 7) = 6/36 = **1/6**

---

## Ejemplo Resuelto 2

> [!example] Regla Aditiva General
> En una clase, el 60% sabe inglés, el 40% sabe francés, y el 20% sabe ambos.
> ¿P(sabe inglés o francés)?
>
> **Solución:**
> P(I) = 0.60, P(F) = 0.40, P(I∩F) = 0.20
>
> P(I∪F) = P(I) + P(F) - P(I∩F) = 0.60 + 0.40 - 0.20 = **0.80**
>
> El 80% sabe al menos uno de los dos idiomas.

---

## Ejemplo Resuelto 3

> [!example] Complemento
> En una fábrica, el 95% de los productos cumplen el estándar.
> ¿P(no cumple)?
>
> P(no cumple) = 1 - P(cumple) = 1 - 0.95 = **0.05**
>
> Es más fácil calcular el complemento que contar todos los defectuosos.

---

## Resumen: ¿Qué regla usar?

```mermaid
graph TD
    P["¿Qué probabilidad querés?"] --> Q1{"¿A y B pueden ocurrir juntos?"}
    Q1 -->|"No (excluyentes)"| R1["P(A∪B) = P(A) + P(B)"]
    Q1 -->|"Sí"| Q2{"¿P(A∩B) la tenés?"}
    Q2 -->|"Sí"| R2["P(A∪B) = P(A) + P(B) - P(A∩B)"]
    Q2 -->|"No"| R3["Primero calcular P(A∩B)"]
```

---

## Enlaces Relacionados

- [[02-Probabilidad-y-Variables-Aleatorias/01-Espacio-Muestral-y-Eventos]] - Espacio muestral
- [[02-Probabilidad-y-Variables-Aleatorias/04-Reglas-de-Probabilidad]] - Reglas de probabilidad
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC