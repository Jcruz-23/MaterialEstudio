---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/4
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Distribución del Promedio"
  - "Distribución Muestral de X̄"
---

# Distribución del Promedio

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=232|Walpole p.240-250]] — Secciones 8.3-8.4: Distribuciones muestrales y TLC
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Propiedades de X̄

Si $X_1, X_2, ..., X_n$ son iid con media μ y varianza σ²:

| Propiedad | Fórmula |
|-----------|---------|
| **Media** | $E(\bar{X}) = \mu$ |
| **Varianza** | $V(\bar{X}) = \frac{\sigma^2}{n}$ |

---

## Casos

### Población Normal
Si $X \sim N(\mu, \sigma^2)$, entonces:
$$\bar{X} \sim N\left(\mu, \frac{\sigma^2}{n}\right)$$

### Población No Normal
Por el **Teorema Central del Límite**:
$$\bar{X} \approx N\left(\mu, \frac{\sigma^2}{n}\right) \text{ para n grande}$$

---

## Ejemplo (Walpole Ej. 5.52)

> [!example] Distribución de X̄
> X ~ N(100, 16), n=25
>
> $\bar{X} \sim N(100, 16/25) = N(100, 0.64)$
>
> σ_X̄ = 0.8
>
> P(99 < X̄ < 101) = P(-1.25 < Z < 1.25) = 0.7888

---

## Distribución de la Suma

Si $Y = \sum X_i$, entonces:

| Caso | Distribución |
|------|--------------|
| Normal | $Y \sim N(n\mu, n\sigma^2)$ |
| No normal (n grande) | $Y \approx N(n\mu, n\sigma^2)$ |

---

## Enlaces Relacionados

- [[04-Distribuciones-Muestrales/01-Estadisticos]] - Estadísticos
- [[04-Distribuciones-Muestrales/03-Teorema-Central-del-Limite]] - TLC
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC