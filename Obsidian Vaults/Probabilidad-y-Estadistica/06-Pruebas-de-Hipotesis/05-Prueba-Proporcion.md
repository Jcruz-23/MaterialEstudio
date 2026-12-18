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
  - "Prueba de Proporción"
  - "Z para proporción"
---

# Prueba de Proporción

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=361|Walpole p.355-365]] — Secciones 10.8-10.9: Pruebas sobre proporciones
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Estadístico

$$Z = \frac{\hat{p} - p_0}{\sqrt{\frac{p_0(1-p_0)}{n}}}$$

---

## Condiciones

- np₀ ≥ 5
- n(1-p₀) ≥ 5

---

## Ejemplo

> [!example] Proporción de defectuosos
> H₀: p = 0.10
> H₁: p < 0.10
> x = 8, n = 100, α = 0.05
>
> p̂ = 8/100 = 0.08
>
> Z = (0.08 - 0.10)/√(0.10×0.90/100) = -0.02/0.03 = -0.667
>
> z₀.₀₅ = -1.645
>
> Como -0.667 > -1.645 → **No rechazar H₀**

---

## Enlaces Relacionados

- [[06-Pruebas-de-Hipotesis/01-Conceptos-y-Procedimiento]] - Conceptos
- [[05-Estimacion/02-Intervalos-de-Confianza]] - IC para proporción
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC