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
  - "Variables Aleatorias"
  - "f.p.m."
  - "f.d.a."
---
 
# Variables Aleatorias

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=81|Walpole p.81-90]] — Sección 3.1: Concepto de variable aleatoria
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=84|Walpole p.90-100]] — Secciones 3.2-3.3: Distribuciones discretas y continuas
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: IUA PYE-CLASE 3 Variable aleatoria.pdf

---

## Definición

> [!info] Variable Aleatoria
> Función que asocia un **número real** a cada resultado del espacio muestral Ω.

$$X: \Omega \rightarrow \mathbb{R}$$

**¿Para qué sirve?** Para traducir resultados "no numéricos" (cara, cruz,成功, fracaso) a números sobre los que podemos hacer cálculos estadísticos.

**Ejemplo:** Moneda → Cara=1, Cruz=0. Ahora X es una variable numérica.

---

## Clasificación

| Tipo | Recorrido | Ejemplo | Ejemplo concreto |
|------|-----------|---------|------------------|
| **Discreta** | Conjunto finito o numerable | Número de éxitos | N° de clientes que llegan, n° de defectos |
| **Continua** | Conjunto infinito no numerable | Tiempo, peso, temperatura | Tiempo de espera, altura, temperatura |

> [!tip] ¿Discreta o continua?
> Si podés **listar** todos los valores posibles (0, 1, 2, ...), es **discreta**. Si los valores están en un **continuo** (0.5, 0.532, 0.5321, ...), es **continua**.

---

## Variables Aleatorias Discretas

### Función de Probabilidad (f.p.m.)

$$P(X = x_i) = p_i, \quad \sum_{i} p_i = 1$$

**Propiedades de la f.p.m.:**
1. Cada $p_i \geq 0$
2. La suma de todas las $p_i$ es exactamente 1
3. $0 \leq P(X = x_i) \leq 1$

### Ejemplo: Dado justo

| x | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| P(X=x) | 1/6 | 1/6 | 1/6 | 1/6 | 1/6 | 1/6 |

**Verificación:** 1/6 + 1/6 + 1/6 + 1/6 + 1/6 + 1/6 = 1 ✓

### Ejemplo 2: Moneda sesgada

P(Cara) = 0.7, P(Cruz) = 0.3

| x | 0 (Cruz) | 1 (Cara) |
|---|----------|----------|
| P(X=x) | 0.3 | 0.7 |

---

## Variables Aleatorias Continuas

### Función de Densidad (f.d.a.)

$$f(x) \geq 0, \quad \int_{-\infty}^{\infty} f(x) dx = 1$$

**Diferencia clave con la discreta:** Para continuas, P(X = valor exacto) = 0 siempre. Solo tiene sentido calcular probabilidades de **intervalos**.

### Probabilidad como área
$$P(a \leq X \leq b) = \int_{a}^{b} f(x) dx$$

**¿Por qué es un área?** Porque la función de densidad define una curva, y la probabilidad de un intervalo es la **área bajo la curva** entre esos dos puntos.

---

## Función de Distribución Acumulada (f.d.a.)

$$F(x) = P(X \leq x)$$

**¿Qué representa?** La probabilidad acumulada de que X tome un valor **menor o igual** a x.

### Propiedades
1. $0 \leq F(x) \leq 1$
2. $F(x)$ es **no decreciente** (si x₁ < x₂, entonces F(x₁) ≤ F(x₂))
3. $\lim_{x \to -\infty} F(x) = 0$, $\lim_{x \to \infty} F(x) = 1$
4. Para discretas: $F(x) = \sum_{x_i \leq x} P(X = x_i)$

### ¿Cómo se relaciona con la f.p.m.?

Para una variable discreta:
- $P(X = x) = F(x) - F(x^-)$ (la "salto" en x)
- $P(a < X \leq b) = F(b) - F(a)$

---

## Ejemplo: Variable Discreta

> [!example] Número de máquinas paradas
> 3 máquinas, cada una con p=0.3 de estar parada.
>
> X = número de máquinas paradas
> X ~ Binomial(n=3, p=0.3)

| x | P(X=x) | F(x) |
|---|--------|------|
| 0 | 0.343 | 0.343 |
| 1 | 0.441 | 0.784 |
| 2 | 0.189 | 0.973 |
| 3 | 0.027 | 1.000 |

**Verificación de f.p.m.:** 0.343 + 0.441 + 0.189 + 0.027 = 1.000 ✓

**Ejemplo de f.d.a.:** F(1) = P(X≤1) = P(X=0) + P(X=1) = 0.343 + 0.441 = 0.784

---

## Ejemplo: Variable Continua

> [!example] Tiempo de espera
> X ~ Exponencial(λ=2), f(x) = 2e⁻²ˣ para x ≥ 0
>
> **P(X > 1):**
> P(X > 1) = 1 - F(1) = e⁻² = 0.1353
>
> **P(0.5 < X < 2):**
> P(0.5 < X < 2) = F(2) - F(0.5) = (1-e⁻⁴) - (1-e⁻¹) = e⁻¹ - e⁻⁴ = 0.3679 - 0.0183 = 0.3496

---

## Resumen de Distribuciones Discretas Comunes

| Distribución | f.p.m. | E(X) | V(X) |
|--------------|--------|------|------|
| Bernoulli(p) | P(1)=p, P(0)=1-p | p | p(1-p) |
| Binomial(n,p) | C(n,x)pˣ(1-p)ⁿ⁻ˣ | np | np(1-p) |
| Poisson(λ) | e⁻λλˣ/x! | λ | λ |
| Geométrica(p) | (1-p)ˣ⁻¹p | 1/p | (1-p)/p² |

---

## Resumen de Distribuciones Continuas Comunes

| Distribución | f.d.a. f(x) | E(X) | V(X) |
|--------------|-------------|------|------|
| Uniforme(a,b) | 1/(b-a) | (a+b)/2 | (b-a)²/12 |
| Normal(μ,σ²) | fórmula gaussiana | μ | σ² |
| Exponencial(λ) | λe⁻λˣ | 1/λ | 1/λ² |

---

## Enlaces Relacionados

- [[02-Probabilidad-y-Variables-Aleatorias/08-Esperanza-y-Varianza]] - Esperanza y varianza
- [[03-Modelos-de-Probabilidad/01-Binomial]] - Distribución binomial
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC