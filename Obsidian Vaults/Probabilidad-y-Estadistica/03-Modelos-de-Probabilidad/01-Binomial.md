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
  - "Distribución Binomial"
  - "Bernoulli"
---

# Distribución Binomial

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=143|Walpole p.143-152]] — Sección 5.2: Distribución binomial
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=152|Walpole p.152-156]] — Sección 5.3: Distribución hipergeométrica
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=158|Walpole p.156-162]] — Sección 5.4: Binomial negativa y geométrica
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: IUA Modelos de probabilidad.pdf

---

## Experimento de Bernoulli

> [!definition] Ensayo de Bernoulli
> Experimento con solo **dos resultados** posibles:
> - **Éxito** (con probabilidad p)
> - **Fracaso** (con probabilidad q = 1-p)
>
> Es el "ladrillo" de la distribución binomial. Un solo ensayo.

**Ejemplos de ensayos de Bernoulli:**
- Moneda: Cara (éxito) / Cruz (fracaso)
- Examen: Aprobado (éxito) / Desaprobado (fracaso)
- Producto: Defectuoso (éxito del evento) / No defectuoso
- Voto: Sí (éxito) / No (fracaso)

---

## Distribución Binomial

> [!definition] Binomial
> Número de éxitos en **n ensayos** independientes de Bernoulli, con probabilidad fija p en cada uno.
>
> $$X \sim Bin(n, p)$$

**¿Qué modela?** Contar éxitos en un número fijo de intentos independientes.


### Fórmula
$$P(X = x) = \binom{n}{x} p^x (1-p)^{n-x}, \quad x = 0, 1, ..., n$$

**¿De dónde sale?**
- $\binom{n}{x}$: formas de elegir cuáles x ensayos son éxitos
- $p^x$: probabilidad de que esos x ensayos sean exitosos
- $(1-p)^{n-x}$: probabilidad de que los restantes sean fracasos

---

## Supuestos

1. Cada ensayo es un experimento de **Bernoulli** (solo 2 resultados)
2. La probabilidad p permanece **fija** en cada ensayo
3. Los ensayos son **independientes** (el resultado de uno no afecta al otro)
4. El número de ensayos **n** es fijo

> [!warning] ¿Cuándo NO es binomial?
> Si cambia la probabilidad entre ensayos (ej: sacar cartas sin reposición), o si no sabés cuántos ensayos hay, no es binomial.

---

## Esperanza y Varianza

| Parámetro | Fórmula | Interpretación |
|-----------|---------|----------------|
| **Media** | $E(X) = np$ | Cantidad "esperada" de éxitos |
| **Varianza** | $V(X) = np(1-p)$ | Dispersión alrededor de la media |

**¿Por qué np?** Si cada ensayo tiene probabilidad p de éxito, y hay n ensayos, lo esperado es np éxitos.

**¿Por qué np(1-p)?** La varianza es mayor cuando p está lejos de 0 y 1 (más incertidumbre). Es máxima cuando p=0.5.

---

## Ejemplo Resuelto

> [!example] Máquinas paradas
> 3 máquinas, p=0.3 de estar parada.
> X = número de máquinas paradas
>
> P(X=0) = C(3,0)(0.3)⁰(0.7)³ = 1·1·0.343 = 0.343
> P(X=1) = C(3,1)(0.3)¹(0.7)² = 3·0.3·0.49 = 0.441
> P(X=2) = C(3,2)(0.3)²(0.7)¹ = 3·0.09·0.7 = 0.189
> P(X=3) = C(3,3)(0.3)³(0.7)⁰ = 1·0.027·1 = 0.027
>
> E(X) = 3(0.3) = 0.9
> V(X) = 3(0.3)(0.7) = 0.63

---

## Ejemplo Resuelto 2

> [!example] Llamadas telefónicas
> En promedio llegan 2 llamadas por minuto. En 5 minutos, ¿P(exactamente 8 llamadas)?
>
> **Nota:** Si bien esto parece Poisson, si n es conocido y fijo, también se puede plantear como Binomial con n grande y p pequeño. Pero Poisson es más natural aquí.
>
> Con Poisson: λ = 2×5 = 10, P(X=8) = e⁻¹⁰·10⁸/8!

---

## Ejemplo Resuelto 3

> [!example] Control de calidad
> Un lote tiene 10% defectuoso. Se eligen 5 productos al azar.
> ¿P(exactamente 2 defectuosos)?
>
> X ~ Bin(5, 0.1)
> P(X=2) = C(5,2)(0.1)²(0.9)³ = 10·0.01·0.729 = **0.0729** (7.29%)
>
> E(X) = 5(0.1) = 0.5 defectuosos esperados
> V(X) = 5(0.1)(0.9) = 0.45

---

## Distribuciones Relacionadas

| Distribución          | Condición            | Fórmula especial                         |
| --------------------- | -------------------- | ---------------------------------------- |
| **Bernoulli**         | n = 1                | Bin(1,p)                                 |
| **Binomial negativa** | Éxitos hasta r veces | Cuántos fracasos antes del r-ésimo éxito |
| **Geométrica**        | Primer éxito         | Cuántos ensayos hasta el primer éxito    |
| **Hipergeométrica**   | Sin reposición       | Mismo problema pero sin reposición       |

> [!tip] ¿Binomial o Hipergeométrica?
> Si la población es **grande** (>20×n), la diferencia es despreciable y se puede usar Binomial como aproximación.

---

## Enlaces Relacionados

- [[02-Probabilidad-y-Variables-Aleatorias/07-Variables-Aleatorias]] - Variables aleatorias
- [[03-Modelos-de-Probabilidad/02-Poisson]] - Distribución Poisson
- [[03-Modelos-de-Probabilidad/05-Aproximaciones-a-la-Normal]] - Aproximación normal
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC