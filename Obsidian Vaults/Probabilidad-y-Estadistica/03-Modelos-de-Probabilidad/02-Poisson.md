---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/3
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Distribución Poisson"
  - "Proceso de Poisson"
---

# Distribución Poisson

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=161|Walpole p.162-170]] — Sección 5.5: Distribución de Poisson y proceso de Poisson
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Definición

> [!definition] Poisson
> Modela el número de ocurrencias de un evento en un **intervalo fijo** de tiempo o espacio.
> $$X \sim Poisson(\lambda)$$
>
> **¿Cuándo usarla?** Cuando contás eventos raros en un continuo: llamadas por hora, defectos por metro, accidentes por día.

### Fórmula
$$P(X = x) = \frac{e^{-\lambda} \lambda^x}{x!}, \quad x = 0, 1, 2, ...$$

**¿De dónde sale?** Es el límite de la Binomial cuando n→∞ y p→0, con np=λ constante.

**Elementos:**
- $e^{-\lambda}$: factor de normalización (para que sume 1)
- $\lambda^x$: contribución de la tasa λ
- $x!$: corrección por el orden de los eventos

---

## Esperanza y Varianza

> [!note] Propiedad especial
> Para Poisson: **E(X) = V(X) = λ**
>
> La media y la varianza son **iguales** y ambas son λ. Esto es una propiedad única de Poisson.

**¿Por qué importa?** Si en tus datos la media ≈ varianza, es una buena señal de que Poisson podría modelarlos. 

---

## Aproximación a la Binomial

Cuando **n grande** y **p pequeña**:
$$\lambda = np$$

**Regla:** n ≥ 20 y p ≤ 0.05, o n ≥ 100 y np ≤ 10

**¿Por qué funciona?** Porque Poisson es exactamente el límite de Binomial en esas condiciones. Y es más fácil de calcular (una sola fórmula vs. factoriales grandes).

---

## Ejemplo Resuelto

> [!example] Ej. 3.76 - Llamadas telefónicas
> Promedio: 3 llamadas por hora. ¿P(exactamente 5)?
>
> X ~ Poisson(λ=3)
>
> P(X=5) = e⁻³ · 3⁵ / 5! = 0.0498 · 243 / 120 = **0.1008** (10.08%)

---

## Ejemplo Resuelto 2

> [!example] Defectos por rollo
> Un rollo de tela tiene en promedio 0.5 defectos por metro.
> ¿P(ningún defecto en 4 metros)?
>
> λ = 0.5 × 4 = 2 defectos por 4 metros
> X ~ Poisson(λ=2)
>
> P(X=0) = e⁻² · 2⁰ / 0! = e⁻² · 1 / 1 = **0.1353** (13.53%)

---

## Ejemplo Resuelto 3

> [!example] Accidentes en una intersección
> En promedio ocurren 1.2 accidentes por mes.
>
> **a) ¿P(más de 2 accidentes en un mes)?**
> X ~ Poisson(λ=1.2)
> P(X>2) = 1 - P(X≤2) = 1 - [P(0)+P(1)+P(2)]
> P(0) = e⁻¹·² = 0.3012
> P(1) = e⁻¹·²·1.2/1 = 0.3614
> P(2) = e⁻¹·²·1.44/2 = 0.2169
> P(X>2) = 1 - (0.3012+0.3614+0.2169) = **0.1205** (12.05%)
>
> **b) ¿P(al menos 1 accidente)?**
> P(X≥1) = 1 - P(X=0) = 1 - 0.3012 = **0.6988** (69.88%)

---

## Propiedades

1. **Naturaleza entera:** solo toma valores 0, 1, 2, ...
2. **Simetría:** cuando λ es grande, se aproxima a Normal
3. **Aditividad:** si X₁ ~ P(λ₁) y X₂ ~ P(λ₂), entonces X₁+X₂ ~ P(λ₁+λ₂)
4. **Independencia:** eventos en intervalos no solapados son independientes

> [!tip] Truco de la aditividad
> Si tenés Poisson(3) y Poisson(5), su suma es Poisson(8). Útil para combinar datos de diferentes períodos.

---

## ¿Cuándo usar Poisson vs Binomial?

| Situación | Distribución |
|-----------|-------------|
| n fijo, p fija, contar éxitos | Binomial |
| n muy grande, p muy pequeña | Poisson (aproximación) |
| Eventos en un continuo (tiempo/espacio) | Poisson |
| λ grande (≥20) | Normal (aproximación) |

---

## Enlaces Relacionados

- [[03-Modelos-de-Probabilidad/01-Binomial]] - Distribución binomial
- [[03-Modelos-de-Probabilidad/03-Exponencial]] - Distribución exponencial
- [[03-Modelos-de-Probabilidad/05-Aproximaciones-a-la-Normal]] - Aproximación normal
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC