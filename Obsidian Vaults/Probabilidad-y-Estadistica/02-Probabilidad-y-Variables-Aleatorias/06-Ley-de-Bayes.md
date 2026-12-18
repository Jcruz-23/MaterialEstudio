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
  - "Ley de Bayes"
  - "Teorema de Bayes"
---

# Ley de Bayes

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=72|Walpole p.65-72]] — Sección 2.7: Regla de Bayes
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Teorema de Bayes

> [!theorem] Bayes
> $$P(B_j|A) = \frac{P(B_j) \cdot P(A|B_j)}{\sum_{i=1}^{k} P(B_i) \cdot P(A|B_i)}$$

Donde $B_1, B_2, ..., B_k$ forman una **partición** del espacio muestral (mutuamente excluyentes y exhaustivos).

**¿Qué hace Bayes?** Invierte la condición: si sabés P(A|Bᵢ) y querés P(Bᵢ|A), Bayes te da la forma de calcularlo.

**En palabras simples:** "Dado que pasó A, ¿cuán probable es que la causa haya sido Bⱼ?"

---

## Probabilidad Total

$$P(A) = \sum_{i=1}^{k} P(B_i) \cdot P(A|B_i)$$

**¿Qué es el denominador de Bayes?** Es exactamente la probabilidad total de A. Por eso Bayes se usa junto con el Teorema de la Probabilidad Total.

---

## Ejemplo Resuelto

> [!example] Vendedores M1 y M2
> - P(M1) = 0.40, P(M2) = 0.60
> - P(Efectivo|M1) = 0.05, P(Efectivo|M2) = 0.02
>
> **P:** Si es efectivo, ¿probabilidad de que sea de M2?

**Solución:**
1. Calcular la probabilidad total (denominador):
   P(Efectivo) = P(M1)·P(E|M1) + P(M2)·P(E|M2)
   P(Efectivo) = 0.40(0.05) + 0.60(0.02) = 0.020 + 0.012 = 0.032

2. Aplicar Bayes:
   P(M2|Efectivo) = P(M2)·P(E|M2) / P(E)
   P(M2|Efectivo) = (0.60 × 0.02) / 0.032 = **0.375**

> [!note] Interpretación
> Aunque M2 produce más ventas (60%), solo el 37.5% de los pagos en efectivo son de M2. Esto es porque M2 tiene una tasa de efectivo más baja (2% vs 5%).

---

## Aplicación Clásica: Prueba de Enfermedad

> [!example] Test Médico
> - P(Enfermo) = 0.01 (1% de la población)
> - P(Positivo|Enfermo) = 0.95 (sensibilidad: detecta el 95% de enfermos)
> - P(Negativo|Sano) = 0.90 (especificidad: el 90% de sanos da negativo)
>   → P(Positivo|Sano) = 0.10 (falsos positivos)
>
> **P:** Si da positivo, ¿probabilidad de estar enfermo?

**Solución paso a paso:**

1. **Identificar las hipótesis:**
   - B₁ = Enfermo, P(B₁) = 0.01
   - B₂ = Sano, P(B₂) = 0.99

2. **Identificar las verosimilitudes:**
   - P(+|Enfermo) = 0.95
   - P(+|Sano) = 0.10

3. **Calcular la probabilidad total:**
   P(+) = P(Enfermo)·P(+|Enfermo) + P(Sano)·P(+|Sano)
   P(+) = 0.01 × 0.95 + 0.99 × 0.10 = 0.0095 + 0.099 = 0.1085

4. **Aplicar Bayes:**
   P(Enfermo|+) = (0.01 × 0.95) / 0.1085 = 0.0095 / 0.1085 = **0.0876** (8.76%)

> [!warning] Paradoja
> Aunque el test parece bueno (95% de sensibilidad, 90% de especificidad), solo el 8.76% de los positivos están realmente enfermos. Esto se debe a que la enfermedad es rara (1%): hay muchos más sanos que enfermos, y los falsos positivos de los sanos "superan" a los verdaderos positivos.

---

## Ejemplo Resuelto 2

> [!example] Control de calidad
> 3 máquinas producen:
> - M1: 30% de la producción, 2% defectuosa
> - M2: 50% de la producción, 3% defectuosa
> - M3: 20% de la producción, 5% defectuosa
>
> **Un producto es defectuoso. ¿De qué máquina es?**
>
> **Solución:**
>
> P(M1|D) = (0.30 × 0.02) / P(D)
> P(M2|D) = (0.50 × 0.03) / P(D)
> P(M3|D) = (0.20 × 0.05) / P(D)
>
> P(D) = 0.30(0.02) + 0.50(0.03) + 0.20(0.05) = 0.006 + 0.015 + 0.010 = 0.031
>
> - P(M1|D) = 0.006 / 0.031 = **0.194** (19.4%)
> - P(M2|D) = 0.015 / 0.031 = **0.484** (48.4%)
> - P(M3|D) = 0.010 / 0.031 = **0.323** (32.3%)
>
> **M2** es la más probable, aunque tiene una tasa de defectos intermedia.

---

## ¿Cómo recordar Bayes?

**Fórmula simplificada:**

$$P(B_j|A) = \frac{P(B_j) \cdot P(A|B_j)}{P(A)}$$

**Truco mental:** "Probabilidad de la causa × verosimilitud / evidencia total"

**Pasos para resolver cualquier problema de Bayes:**
1. Identificar las "causas" (particiones B₁, B₂, ..., Bₖ)
2. Dar las probabilidades iniciales P(Bᵢ) — son las "antes de ver la evidencia"
3. Dar las verosimilitudes P(A|Bᵢ) — "qué tan probable es la evidencia dado cada causa"
4. Calcular P(A) con la probabilidad total
5. Dividir: P(Bᵢ)·P(A|Bᵢ) / P(A)

---

## Enlaces Relacionados

- [[02-Probabilidad-y-Variables-Aleatorias/05-Independencia-y-Total]] - Independencia y probabilidad total
- [[02-Probabilidad-y-Variables-Aleatorias/04-Reglas-de-Probabilidad]] - Reglas de probabilidad
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC