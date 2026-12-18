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
  - "Chi-cuadrado"
  - "t de Student"
  - "Distribución F"
---

# Distribuciones Exactas

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=200|Walpole p.200-205]] — Sección 6.7: Distribución chi cuadrada
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=246|Walpole p.255-260]] — Sección 8.6: Distribución t
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=251|Walpole p.260-264]] — Sección 8.7: Distribución F
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: Distribuciones en el muestreo- Est II.pdf

---

## Chi-cuadrado (χ²)

> [!definition] Chi-cuadrado
> Si $Z_1, Z_2, ..., Z_k$ son N(0,1) independientes:
> $$\chi^2 = Z_1^2 + Z_2^2 + ... + Z_k^2 \sim \chi^2(k)$$

### Aplicación: Varianza Poblacional
$$\frac{(n-1)S^2}{\sigma^2} \sim \chi^2(n-1)$$

---

## t de Student

> [!definition] t de Student
> Si Z ~ N(0,1) y V ~ χ²(k) independientes:
> $$t = \frac{Z}{\sqrt{V/k}} \sim t(k)$$

### Aplicación: Media con σ desconocida
$$t = \frac{\bar{X} - \mu}{S/\sqrt{n}} \sim t(n-1)$$

---

## F de Snedecor

> [!definition] F de Snedecor
> Si U ~ χ²(k₁) y V ~ χ²(k₂) independientes:
> $$F = \frac{U/k_1}{V/k_2} \sim F(k_1, k_2)$$

### Aplicación: Comparar varianzas
$$F = \frac{S_1^2}{S_2^2} \sim F(n_1-1, n_2-1)$$

---

## Comparación de Distribuciones

| Distribución | Uso | σ conocido | σ desconocido |
|--------------|-----|------------|---------------|
| **Normal (Z)** | Media | ✓ (n grande) | ✗ |
| **t de Student** | Media | ✗ | ✓ (n < 30) |
| **χ²** | Varianza | ✗ | ✓ |
| **F** | Dos varianzas | ✗ | ✓ |

---

## Ejemplo (Clase IUA)

> [!example] t de Student
> X ~ N(μ, σ²), n=11, s²=42.25, μ₀=163
>
> gl = n-1 = 10
>
> t = (x̄ - μ₀)/(s/√n)

---

## Enlaces Relacionados

- [[04-Distribuciones-Muestrales/01-Estadisticos]] - Estadísticos
- [[04-Distribuciones-Muestrales/03-Teorema-Central-del-Limite]] - TLC
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC