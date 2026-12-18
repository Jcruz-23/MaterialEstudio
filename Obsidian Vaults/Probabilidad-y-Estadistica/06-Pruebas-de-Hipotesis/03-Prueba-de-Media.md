---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/6
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Prueba de Media"
  - "Z para media"
  - "t para media"
---

# Prueba de Media

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=336|Walpole p.340-355]] — Secciones 10.4-10.5: Pruebas sobre medias
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Casos

| Caso | σ conocida | σ desconocida |
|------|------------|---------------|
| **n ≥ 30** | Z | t (o Z como aprox.) |
| **n < 30 (Normal)** | Z | t |

---

## Estadísticos

### σ conocida
$$Z = \frac{\bar{X} - \mu_0}{\sigma/\sqrt{n}}$$

### σ desconocida
$$t = \frac{\bar{X} - \mu_0}{S/\sqrt{n}} \sim t(n-1)$$

---

## Ejemplo Resuelto

> [!example] Cookies (σ conocida)
> H₀: μ = 368, H₁: μ > 368
> x̄ = 372.5, σ = 15, n = 25, α = 0.05
>
> Z = (372.5 - 368)/(15/√25) = 1.5
>
> z₀.₀₅ = 1.645
>
> Como 1.5 < 1.645 → **No rechazar H₀**

---

## Regiones Críticas

| H₁ | Región de rechazo |
|-----|-------------------|
| μ ≠ μ₀ | Z > z_{α/2} o Z < -z_{α/2} |
| μ > μ₀ | Z > z_α |
| μ < μ₀ | Z < -z_α |

---

## Enlaces Relacionados

- [[06-Pruebas-de-Hipotesis/01-Conceptos-y-Procedimiento]] - Conceptos
- [[06-Pruebas-de-Hipotesis/04-Prueba-de-Varianza]] - Prueba de varianza
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC