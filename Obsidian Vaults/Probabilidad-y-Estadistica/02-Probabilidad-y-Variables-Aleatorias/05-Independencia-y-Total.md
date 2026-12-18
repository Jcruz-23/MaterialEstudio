---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/2
date: 2026-09-05
status: activo
tipo: concepto
aliases:
  - "Independencia de Eventos"
  - "Probabilidad Total"
  - "Teorema de la Probabilidad Total"
---

# Independencia y Probabilidad Total

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=58|Walpole p.58-65]] — Sección 2.6: Probabilidad condicional e independencia
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Definición de Probabilidad Condicional

> [!info] Probabilidad Condicional
> Probabilidad de que ocurra A **sabiendo** que ocurrió B:
> $$P(A|B) = \frac{P(A \cap B)}{P(B)}, \quad P(B) > 0$$

**¿Qué significa "dado que"?** Significa que **restringimos** el espacio muestral a solo los casos donde B ocurrió. De esos casos, vemos cuántos también cumplen A.

**Ejemplo:** En un grupo de 100 personas, 60 son mujeres y 40 son hombres. De las mujeres, 20 son ingenieras.
P(ingeniera | mujer) = 20/60 = 1/3

---

## Independencia de Eventos

**Por qué importa:** determina si se puede simplificar la regla del producto.

> [!info] Eventos Independientes
> A y B son independientes si:
> $$P(A|B) = P(A) \quad \Rightarrow \quad P(A \cap B) = P(A) \cdot P(B)$$
> Equivale a: P(B|A) = P(B)

**¿Qué significa intuitivamente?** Que saber que B ocurrió **no cambia** la probabilidad de que A ocurra. No hay influencia entre ellos.

**Ejemplo de independencia:** Lanzar dos dados. Que el primero salga 6 no afecta nada al segundo.

**Ejemplo de dependencia:** Sacar cartas de una baraja sin reposición. Si sacás un As, la probabilidad de sacar otro As cambia.

### Cómo verificarlo con una tabla

Si en una tabla de probabilidades conjuntas basta con que **un solo casillero** sea distinto del producto de sus marginales, los eventos son **dependientes**. Si todos coinciden, son **independientes**.

#### Ejemplo de verificación

|       | $B_1$ | $B_2$ | Marginal A |
|-------|-------|-------|------------|
| $A_1$ | 0.30  | 0.20  | 0.50       |
| $A_2$ | 0.10  | 0.40  | 0.50       |
| **Marginal B** | 0.40 | 0.60 | 1.00 |

**Test:** ¿$P(A_1 \cap B_1) = P(A_1) \cdot P(B_1)$?

$0.30 \neq 0.50 \times 0.40 = 0.20$ → **Dependientes**

> [!tip] Verificación rápida
> Si **todas** las celdas internas cumplen P(Aᵢ∩Bⱼ) = P(Aᵢ)·P(Bⱼ), son independientes. Si **una sola** no cumple, son dependientes.

---

## Teorema de la Probabilidad Total

**Para qué se usa:** calcular $P(B)$ cuando $B$ puede ocurrir junto a distintas "causas" o particiones $A_1, A_2, \dots, A_n$ del espacio muestral.

$$P(B) = \sum_{i=1}^{n} P(B|A_i) \cdot P(A_i)$$

**Cómo usarlo:**
1. Identificar todas las particiones $A_i$ que cubren todo el espacio muestral
2. Multiplicar cada una por la probabilidad condicional de $B$ dado esa partición
3. Sumar todo

### Ejemplo

> [!example] Vendedores M1 y M2
> - P(M1) = 0.40, P(M2) = 0.60
> - P(Efectivo|M1) = 0.05, P(Efectivo|M2) = 0.02
>
> **P(Efectivo)** usando probabilidad total:
>
> P(Efectivo) = P(Efectivo|M1)·P(M1) + P(Efectivo|M2)·P(M2)
> P(Efectivo) = 0.05 × 0.40 + 0.02 × 0.60 = 0.032

---

## Ejemplo Resuelto: Vendedores

> [!example] P(M2|Efectivo)
> Usando el teorema de Bayes (que verás en la nota siguiente):
>
> P(M2|Efectivo) = P(M2 ∩ Efectivo) / P(Efectivo)
> P(M2|Efectivo) = (0.60 × 0.02) / 0.032 = **0.375**

---

## Ejemplo Resuelto 2

> [!example] Fábrica con 3 turnos
> - Turno A: produce 50%, defectuoso 2%
> - Turno B: produce 30%, defectuoso 3%
> - Turno C: produce 20%, defectuoso 5%
>
> **P(defectuoso):**
> P(D) = P(D|A)·P(A) + P(D|B)·P(B) + P(D|C)·P(C)
> P(D) = 0.02×0.50 + 0.03×0.30 + 0.05×0.20
> P(D) = 0.010 + 0.009 + 0.010 = **0.029** (2.9%)

---

## Diagrama de Resumen

```mermaid
graph TD
    PTC["¿P(B) con múltiples causas?"] --> PT["Usar Probabilidad Total"]
    PT --> PTI["P(B) = Σ P(B|Ai)·P(Ai)"]
    PTC2["¿P(Ai|B)? Saber la causa dado el efecto"] --> PB["Usar Bayes"]
    PB --> PBI["P(Ai|B) = P(Ai)·P(B|Ai) / P(B)"]
```

---

## Enlaces Relacionados

- [[02-Probabilidad-y-Variables-Aleatorias/04-Reglas-de-Probabilidad]] - Reglas de probabilidad
- [[02-Probabilidad-y-Variables-Aleatorias/06-Ley-de-Bayes]] - Teorema de Bayes
- [[02-Probabilidad-y-Variables-Aleatorias/02-Probabilidad]] - Probabilidad básica
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC
