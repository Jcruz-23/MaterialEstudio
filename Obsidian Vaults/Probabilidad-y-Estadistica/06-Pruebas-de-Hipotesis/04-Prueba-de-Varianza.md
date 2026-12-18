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
  - "Prueba de Varianza"
  - "Chi-cuadrado para varianza"
---

# Prueba de Varianza

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=366|Walpole p.365-375]] — Sección 10.10: Pruebas sobre varianzas
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Estadístico

Para una muestra de una población Normal:

$$\chi^2 = \frac{(n-1)S^2}{\sigma_0^2} \sim \chi^2(n-1)$$

---

## Casos

### Una varianza

| H₁ | Región de rechazo |
|-----|-------------------|
| σ² ≠ σ₀² | χ² > χ²_{α/2} o χ² < χ²_{1-α/2} |
| σ² > σ₀² | χ² > χ²_α |
| σ² < σ₀² | χ² < χ²_{1-α} |

### Dos varianzas (F)

$$F = \frac{S_1^2}{S_2^2} \sim F(n_1-1, n_2-1)$$

---

## Ejemplo

> [!example] Prueba de varianza
> H₀: σ² = 225 (σ=15)
> H₁: σ² > 225
> s² = 400, n = 25, α = 0.05
>
> χ² = (24)(400)/225 = 42.67
>
> χ²₀.₀₅(24) = 36.415
>
> Como 42.67 > 36.415 → **Rechazar H₀**

---

## Enlaces Relacionados

- [[06-Pruebas-de-Hipotesis/03-Prueba-de-Media]] - Prueba de media
- [[04-Distribuciones-Muestrales/04-Distribuciones-Exactas]] - Chi-cuadrado
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC