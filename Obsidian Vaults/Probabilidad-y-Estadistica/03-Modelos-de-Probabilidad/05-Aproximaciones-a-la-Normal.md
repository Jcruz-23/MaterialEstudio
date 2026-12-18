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
  - "Aproximación Normal"
  - "Corrección por Continuidad"
---
# Aproximaciones a la Normal

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=187|Walpole p.182-194]] — Sección 6.5: Aproximación normal a la binomial
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: IUA PROPIEDADES DE LA NORMAL-Aproximaciones.pptx.pdf

---

## Aproximación Normal a la Binomial

> [!theorem] Condición
> Cuando **n grande** y **p no extremo**:
> $$X \sim Bin(n, p) \approx N(np, np(1-p))$$
>
> **¿Por qué funciona?** Por el Teorema Central del Límite: la binomial es suma de n ensayos de Bernoulli, y para n grande se aproxima a Normal.

![[ZCapturas/Pasted image 20260908112217.png|379]]

**Regla:** np ≥ 5 y n(1-p) ≥ 5

### Corrección por Continuidad

Para mejorar la aproximación, restar 0.5 al límite inferior y sumar 0.5 al superior:

$$P(a \leq X \leq b) \approx P(a - 0.5 \leq Y \leq b + 0.5)$$

**¿Por qué?** Porque la Binomial es discreta y la Normal es continua. La corrección "cubre" el punto discreto con un intervalo continuo.

**¿Cuándo usarla?** Siempre que uses la aproximación Normal a Binomial. Especialmente importante cuando n no es muy grande.

---

## Ejemplo Resuelto (Walpole Ej. 4.49)

> [!example] Cinturones de seguridad
> n=184, p=0.7, ¿P(X ≥ 160)?
>
> **Sin corrección:**
> μ = 184(0.7) = 128.8
> σ² = 184(0.7)(0.3) = 38.64, σ = 6.216
> Z = (160 - 128.8)/6.216 = 5.02 → P ≈ 0
>
> **Con corrección:**
> P(X ≥ 159.5) → Z = (159.5 - 128.8)/6.216 = 4.94 → P ≈ 0

---

## Ejemplo Resuelto 2

> [!example] Monedas
> Se lanza una moneda 100 veces. ¿P(exactamente 50 caras)?
>
> X ~ Bin(100, 0.5)
> μ = 100(0.5) = 50, σ² = 100(0.5)(0.5) = 25, σ = 5
>
> **Con corrección:**
> P(49.5 ≤ X ≤ 50.5)
> Z₁ = (49.5-50)/5 = -0.1
> Z₂ = (50.5-50)/5 = 0.1
> P(-0.1 ≤ Z ≤ 0.1) = Φ(0.1) - Φ(-0.1) = 0.5398 - 0.4602 = **0.0796** (7.96%)

---

## Ejemplo Resuelto 3

> [!example] Defectuoso
> Un lote tiene 20% defectuoso. Se eligen 80 productos.
> ¿P(más de 20 defectuosos)?
>
> X ~ Bin(80, 0.2)
> μ = 80(0.2) = 16, σ² = 80(0.2)(0.8) = 12.8, σ = 3.578
>
> P(X > 20) = P(X ≥ 21) ≈ P(X ≥ 20.5) [corrección]
> Z = (20.5 - 16)/3.578 = 1.26
> P(Z > 1.26) = 1 - 0.8962 = **0.1038** (10.38%)

---

## Aproximación Normal a la Poisson

> [!theorem] Condición
> Cuando **λ grande**:
> $$X \sim Poisson(\lambda) \approx N(\lambda, \lambda)$$
>
> **Regla:** λ ≥ 20

**¿Por qué?** Poisson(λ) es el límite de Binomial(n,p) con np=λ. Para λ grande, ya pasamos por el límite de Binomial, y llegamos a Normal.

---

## Resumen de Aproximaciones

| Distribución | Aproximación | Condición | μ | σ² |
|--------------|--------------|-----------|---|-----|
| Binomial → Normal | $N(np, npq)$ | np ≥ 5 y nq ≥ 5 | np | np(1-p) |
| Poisson → Normal | $N(\lambda, \lambda)$ | λ ≥ 20 | λ | λ |

### ¿Cuándo usar cada una?

```mermaid
graph TD
    P["¿Qué distribución tenés?"] --> B{"Binomial?"}
    B -->|"n grande, p no extremo"| BN["Usar Normal(μ=np, σ²=npq)"]
    B -->|"n pequeño o p extremo"| BD["Usar Binomial directamente"]
    P --> PO{"Poisson?"}
    PO -->|"λ ≥ 20"| PN["Usar Normal(μ=λ, σ²=λ)"]
    PO -->|"λ < 20"| POD["Usar Poisson directamente"]
```

---

## Enlaces Relacionados

- [[03-Modelos-de-Probabilidad/01-Binomial]] - Binomial
- [[03-Modelos-de-Probabilidad/02-Poisson]] - Poisson
- [[03-Modelos-de-Probabilidad/04-Normal]] - Normal
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC